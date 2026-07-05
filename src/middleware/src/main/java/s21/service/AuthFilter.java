package s21.service;


import s21.exception.error.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthFilter {

    private final AuthGrpcClient authClient;


    public void doFilter(HttpServletRequest request) {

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
