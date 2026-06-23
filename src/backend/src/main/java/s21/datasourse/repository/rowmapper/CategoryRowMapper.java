package s21.datasourse.repository.rowmapper;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import s21.datasourse.entity.AddressEntity;
import s21.datasourse.entity.CategoryEntity;
import s21.domain.model.Category;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

@Component
public class CategoryRowMapper implements RowMapper<CategoryEntity> {
    @Override
    public CategoryEntity mapRow(ResultSet rs, int rowNum) throws SQLException {

        CategoryEntity categoryEntity = new CategoryEntity();
        categoryEntity.setId(rs.getObject("id", UUID.class));
        categoryEntity.setName(rs.getString("name"));
        return categoryEntity;

    }
}
