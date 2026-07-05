package s21.datasourse.repository.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import s21.datasourse.mapper.ImageMapper;
import s21.datasourse.repository.ImageRepository;
import s21.datasourse.repository.rowmapper.ImageRowMapper;
import s21.domain.model.Address;
import s21.domain.model.Image;

import java.awt.*;
import java.util.UUID;


@Repository
@RequiredArgsConstructor
public class ImageRepositoryImpl implements ImageRepository {
    private final NamedParameterJdbcTemplate template;
    private final ImageMapper imageMapper;
    private final ImageRowMapper rowMapper;

    @Override
    public UUID save(Image image) {
        var entityImage = imageMapper.imageToEntity(image);
        String sql = "INSERT INTO images (id, image) VALUES (:id, :image) returning ID;";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("id", entityImage.getId())
                .addValue("image", entityImage.getImage());
        return template.queryForObject(sql,source, UUID.class);
    }

    @Override
    public Image get(UUID id) {
        String sql = "SELECT * FROM images WHERE id=:id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        var entityImage = template.queryForObject(sql,source,rowMapper);
        return imageMapper.entityToImage(entityImage);
    }

    @Override
    public Integer update(UUID id, byte[] image) {
        String sql ="UPDATE images SET image=:image WHERE id=:id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id)
                .addValue("image", image);
       return template.update(sql,source);
    }

    @Override
    public void delete(UUID id) {
        String sql = "DELETE from images WHERE id =:id;";
        SqlParameterSource source = new MapSqlParameterSource("id", id);
        template.update(sql,source);
    }

    @Override
    public Boolean exist(UUID id) {
        String sql = "SELECT EXISTS(SELECT 1 FROM images WHERE id =:id); ";
        SqlParameterSource source = new MapSqlParameterSource("id", id);
        return  Boolean.TRUE.equals(template.queryForObject(sql, source, Boolean.class));
    }
}
