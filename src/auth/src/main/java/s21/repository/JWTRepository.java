package s21.repository;

import s21.repository.entity.TokenEntity;

import java.util.UUID;

public interface JWTRepository {
    void save(TokenEntity tokenEntity);
    String getTokenById(UUID id);
}
