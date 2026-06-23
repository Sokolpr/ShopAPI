package s21.datasourse.repository.impl;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import s21.datasourse.mapper.CategoryMapper;
import s21.datasourse.repository.CategoryRepository;
import s21.datasourse.repository.rowmapper.CategoryRowMapper;
import s21.domain.model.Category;
import s21.web.dto.response.CategoryResponse;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CategoryRepositoryImpl implements CategoryRepository {
    private final NamedParameterJdbcTemplate template;
    private final CategoryMapper categoryMapper;
    private final CategoryRowMapper rowMapper;

    @Override
    public UUID save(Category category) {
        var categoryEntity = categoryMapper.categoryToEntity(category);
        String sql = "INSERT INTO category (id,name)" +
                "VALUES (:id, :name) RETURNING id;";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("id", categoryEntity.getId())
                .addValue("name", categoryEntity.getName());
        return template.queryForObject(sql,source, UUID.class);
    }

    @Override
    public Category getById(UUID id) {
        String sql  = "SELECT * FROM category WHERE id=:id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        var categoryEntity =  template.queryForObject(sql,source, rowMapper);
        return categoryMapper.entityToCategory(categoryEntity);
    }

    @Override
    public Integer update(UUID id, String name) {
        String sql = "UPDATE category SET name=:name WHERE id =:id;";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("id",id).
                addValue("name",name);
       return template.update(sql,source);
    }

    @Override
    public void deleteById(UUID id) {
        String sql  = "DELETE FROM category WHERE id=:id;";
        SqlParameterSource source = new MapSqlParameterSource("id", id);
        template.update(sql,source);
    }

    @Override
    public boolean exist(String name) {
        String sql = "SELECT EXISTS(SELECT 1 FROM category WHERE name=:name); ";
        SqlParameterSource source = new MapSqlParameterSource("name", name);
        return Boolean.TRUE.equals(template.queryForObject(sql, source, Boolean.class));
    }

    @Override
    public UUID getByName(String name) {
        String sql = "SELECT id from category WHERE name=:name";
        SqlParameterSource source = new MapSqlParameterSource("name",name);
        return template.queryForObject(sql,source, UUID.class);
    }
}
