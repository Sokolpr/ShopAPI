package s21.datasourse.repository.rowmapper;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import s21.datasourse.entity.ProductEntity;
import s21.datasourse.entity.SupplierEntity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

@Component
public class SupplierRowMapper implements RowMapper<SupplierEntity> {
    @Override
    public SupplierEntity mapRow(ResultSet rs, int rowNum) throws SQLException {

        SupplierEntity supplierEntity = new SupplierEntity();
        supplierEntity.setId(rs.getObject("id", UUID.class));
        supplierEntity.setName(rs.getString("name"));
        supplierEntity.setAddressId(rs.getObject("address_id", UUID.class));
        supplierEntity.setPhoneNumber(rs.getString("phone_number"));
        return supplierEntity;

    }
}
