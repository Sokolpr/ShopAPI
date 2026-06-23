package s21.repository.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import s21.repository.JWTRepository;
import s21.repository.entity.TokenEntity;

import java.util.UUID;

@Repository
@AllArgsConstructor
@Slf4j
public class JWTRepositoryImpl implements JWTRepository {
   private final NamedParameterJdbcTemplate template;


    @Override
    public void save(TokenEntity tokenEntity) {
        String sql="update tokens set token=:token where id=:id";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("id",tokenEntity.getId())
                .addValue("token",tokenEntity.getToken());
        log.info("ошибка нет");
        template.update(sql,source);
        log.info("ошибка есть");
    }



    @Override
    public String getTokenById(UUID id) {
        String sql = "Select token from tokens where id=:id";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        return template.queryForObject(sql,source,String.class);
    }
}
