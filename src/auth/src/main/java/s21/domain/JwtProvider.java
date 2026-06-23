package s21.domain;

import java.util.UUID;

public interface JwtProvider {
    String generateAccessToken(UUID id);

    String generateRefreshToken(UUID id );

    void validateRefreshToken(String token);

    void validateAccessToken(String token);

    UUID getSubject(String token, String type);
}
