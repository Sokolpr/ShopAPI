package s21.service.auth;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.GenericFilterBean;
import s21.service.model.JwtAuthentication;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthFilter extends GenericFilterBean {

    private final AuthGrpcClient authClient;


    private static final List<String> EXCLUDED_PATHS = List.of(
            // Публичные эндпоинты
            "/api/v1/register",
            "/api/v1/auth",
            "/api/v1/reset",
            // Swagger UI
            "/swagger-ui",
            "/swagger-ui.html",
            "/api/v1/swagger",
            "/api/v1/swagger-ui",
            "/api/v1/swagger/swagger-ui/index.html",
            "/api/v1/swagger/index.html",
            // API Docs
            "/api/backend/v3/api-docs",
            "/v3/api-docs",
            "/v3/api-docs.yaml",
            // Webjars и ресурсы
            "/webjars",
            "/swagger-resources"
    );

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String requestURI = request.getRequestURI();
        log.info("мы тут");
        if (shouldNotFilter(requestURI)) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            String authHeader = request.getHeader("Authorization");
            if (authHeader == null) throw new SecurityException("Авторизация не пройдена");
            if (!authHeader.startsWith("Bearer ")) throw new SecurityException("Авторизация не пройдена");
            var token = authHeader.substring(7);
            var user = authClient.validateAccessToken(token);

            if (user.getIsAuthenticated()) {
                JwtAuthentication authentication = JwtAuthentication.builder()
                        .isAuthenticated(true)
                        .uuid(UUID.fromString(user.getId()))
                        .build();
                SecurityContextHolder.getContext().setAuthentication(authentication);
                filterChain.doFilter(request, response);
                return;
            }
            throw new SecurityException("Авторизация не пройдена");
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
        }

    }

    private boolean shouldNotFilter(String requestURI) {
        return EXCLUDED_PATHS.stream().anyMatch(requestURI::startsWith);
    }

}
