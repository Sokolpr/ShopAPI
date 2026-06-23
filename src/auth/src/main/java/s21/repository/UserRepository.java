package s21.repository;

import s21.repository.entity.UserEntity;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Boolean existByLogin(String login);

    void save(UserEntity user);

    Optional<UserEntity> findByLogin(String login);

    void updatePassword(String login, String password);

    Optional<UserEntity> getById(UUID id);
}
