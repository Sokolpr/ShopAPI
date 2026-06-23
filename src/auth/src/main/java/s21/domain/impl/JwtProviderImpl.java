package s21.domain.impl;

import s21.domain.JwtProvider;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtProviderImpl implements JwtProvider {

    private final SecretKey accessSecret;
    private final SecretKey refreshSecret;
    private final Integer lifeTimeAccess;
    private final Integer lifeTimeRefresh;

    public JwtProviderImpl(@Value("${jwt.secret-access}") String accessSecret,
                           @Value("${jwt.life-time-refresh}") Integer lifeTimeRefresh,
                           @Value("${jwt.life-time-access}") Integer lifeTimeAccess,
                           @Value("${jwt.secret-refresh}") String refreshSecret) {
        this.accessSecret = Keys.hmacShaKeyFor(accessSecret.getBytes(StandardCharsets.UTF_8));
        this.lifeTimeRefresh = lifeTimeRefresh;
        this.lifeTimeAccess = lifeTimeAccess;
        this.refreshSecret = Keys.hmacShaKeyFor(refreshSecret.getBytes(StandardCharsets.UTF_8));
    }


    @Override
    public String generateAccessToken(UUID id) {
        return Jwts.builder()
                .subject(id.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + lifeTimeAccess))
                .signWith(accessSecret)
                .compact();
    }

    @Override
    public String generateRefreshToken(UUID id) {
        return Jwts.builder()
                .subject(id.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + lifeTimeRefresh))
                .signWith(refreshSecret)
                .compact();
    }

    @Override
    public void validateRefreshToken(String token) {
         validateToken(token, refreshSecret);
    }

    @Override
    public void validateAccessToken(String token) {
         validateToken(token, accessSecret);
    }

    @Override
    public UUID getSubject(String token, String type) {
        JwtParser jwtParser = Jwts.parser().verifyWith( type.equals("refresh")?
                refreshSecret:accessSecret
        ).build();
        return  UUID.fromString(
                jwtParser.parseSignedClaims(token).getPayload().getSubject()
        );

    }

    private void validateToken(String token, SecretKey secretKey) {
        try {
            Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token);
        } catch (UnsupportedJwtException unsEx) {
            throw new RuntimeException("Unsupported jwt");
        } catch (MalformedJwtException mjEx) {
            throw new RuntimeException("Malformed jwt");
        } catch (SignatureException sEx) {
            throw new RuntimeException("Invalid signature");
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("Токен истек");
        } catch (Exception e) {
            throw new RuntimeException("Invalid token");
        }
    }
}
