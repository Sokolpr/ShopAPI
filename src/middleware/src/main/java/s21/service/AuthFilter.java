package s21.service;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.GenericFilterBean;
import s21.exception.error.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class AuthFilter extends GenericFilterBean {

    private final AuthGrpcClient authClient;


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null) throw new UnauthorizedException("Авторизация не пройдена");
        if (!authHeader.startsWith("Bearer ")) throw new UnauthorizedException("Авторизация не пройдена");
        var token = authHeader.substring(7);
        var user = authClient.validateAccessToken(token);

        if (user.getIsAuthenticated()) {
            //можно проверять его роли наделять правами и тд
            return;
        }
        throw new UnauthorizedException("Авторизация не пройдена");
    }
}
