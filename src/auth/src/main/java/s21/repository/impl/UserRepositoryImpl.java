package s21.repository.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import s21.repository.UserRepository;
import s21.repository.entity.UserEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
@Slf4j
public class UserRepositoryImpl implements UserRepository {
    private final NamedParameterJdbcTemplate template;

    @Override
    public Boolean existByLogin(String login) {
        String sql = "SELECT EXISTS (SELECT 1 from users where login=:login)";
        SqlParameterSource source = new MapSqlParameterSource("login", login);
        return Boolean.TRUE.equals(template.queryForObject(sql, source, Boolean.class));
    }

    @Override
    public void save(UserEntity user) {
        String sql = "Insert into users (id,login,name,surname,phone_number,email,password,roles)" +
                "values (:id,:login,:name,:surname,:phone_number,:email,:password,:roles) returning id";
        SqlParameterSource source = new MapSqlParameterSource("id", user.getId())
                .addValue("login", user.getLogin())
                .addValue("name", user.getName())
                .addValue("surname", user.getSurname())
                .addValue("phone_number", user.getPhoneNumber())
                .addValue("email", user.getEmail())
                .addValue("password", user.getPassword())
                .addValue("roles", user.getRoles());
        template.queryForObject(sql, source, UUID.class);
    }

    @Override
    public Optional<UserEntity> findByLogin(String login) {
        String sql = "select * from users where login = :login";
        SqlParameterSource source = new MapSqlParameterSource("login", login);
        try {
            return Optional.ofNullable(
                    template.queryForObject(sql, source, (rs, rowNum) -> {
                                UserEntity userEntity = new UserEntity();
                                userEntity.setId(rs.getObject("id", UUID.class));
                                userEntity.setLogin(rs.getString("login"));
                                userEntity.setName(rs.getString("name"));
                                userEntity.setSurname(rs.getString("surname"));
                                userEntity.setPhoneNumber(rs.getString("phone_number"));
                                userEntity.setPassword(rs.getString("password"));
                                userEntity.setRoles(rs.getString("roles"));
                                userEntity.setEmail(rs.getString("email"));
                                return userEntity;
                            }
                    )
            );
        } catch (EmptyResultDataAccessException ex) {
            return Optional.empty();
        }

    }

    @Override
    public void updatePassword(String login, String password) {
        String sql = "Update users set password=:password where login=:login";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("login", login)
                .addValue("password", password);
        template.update(sql, source);
    }

    @Override
    public Optional< UserEntity> getById(UUID id) {
        String sql = "select * from users where id = :id";
        SqlParameterSource source = new MapSqlParameterSource("id", id);
        try {
            return Optional.ofNullable(
                    template.queryForObject(sql, source, (rs, rowNum) -> {
                                UserEntity userEntity = new UserEntity();
                                userEntity.setId(rs.getObject("id", UUID.class));
                                userEntity.setLogin(rs.getString("login"));
                                userEntity.setName(rs.getString("name"));
                                userEntity.setSurname(rs.getString("surname"));
                                userEntity.setPhoneNumber(rs.getString("phone_number"));
                                userEntity.setPassword(rs.getString("password"));
                                userEntity.setRoles(rs.getString("roles"));
                                userEntity.setEmail(rs.getString("email"));
                                return userEntity;
                            }
                    )
            );
        } catch (EmptyResultDataAccessException ex) {
            return Optional.empty();
        }
    }
}
