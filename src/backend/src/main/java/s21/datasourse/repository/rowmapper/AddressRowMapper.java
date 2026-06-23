package s21.datasourse.repository.rowmapper;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import s21.datasourse.entity.AddressEntity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

@Component
public class AddressRowMapper implements RowMapper<AddressEntity> {
    @Override
    public AddressEntity mapRow(ResultSet rs, int rowNum) throws SQLException {

        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(rs.getObject("id", UUID.class));
        addressEntity.setCity(rs.getString("city"));
        addressEntity.setCountry(rs.getString("country"));
        addressEntity.setStreet(rs.getString("street"));
        return addressEntity;

    }
}
