package s21.datasourse.repository.rowmapper;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import s21.datasourse.entity.ClientEntity;
import s21.datasourse.entity.ProductEntity;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.UUID;
@Component
public class ProductRowMapper implements RowMapper<ProductEntity> {
    @Override
    public ProductEntity mapRow(ResultSet rs, int rowNum) throws SQLException {

        ProductEntity productEntity = new ProductEntity();
        productEntity.setId(rs.getObject("id", UUID.class));
        productEntity.setName(rs.getString("client_name"));
        productEntity.setCategoryId(rs.getObject("category_id", UUID.class));
        productEntity.setPrice(rs.getBigDecimal("price"));
        productEntity.setAvailableStock(rs.getInt("available_stock"));
        productEntity.setLastUpdateDate(rs.getDate("last_update_date").toLocalDate());
        productEntity.setSupplierId(rs.getObject("supplier_id", UUID.class));
        productEntity.setImageId(rs.getObject("image_id", UUID.class));
        return productEntity;

    }
}
