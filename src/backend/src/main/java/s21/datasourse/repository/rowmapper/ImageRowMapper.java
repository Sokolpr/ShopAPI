package s21.datasourse.repository.rowmapper;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import s21.datasourse.entity.ImageEntity;
import s21.datasourse.entity.ProductEntity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

@Component
public class ImageRowMapper implements RowMapper<ImageEntity> {
    @Override
    public ImageEntity mapRow(ResultSet rs, int rowNum) throws SQLException {

        ImageEntity imageEntity = new ImageEntity();
        imageEntity.setId(rs.getObject("id", UUID.class));
        imageEntity.setImage(rs.getBytes("image"));
        return imageEntity;

    }
}
