package s21.datasourse.repository.rowmapper;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import s21.datasourse.entity.AddressEntity;
import s21.datasourse.entity.ClientEntity;

import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.UUID;

@Component
public class ClientRowMapper implements RowMapper<ClientEntity> {
    @Override
    public ClientEntity mapRow(ResultSet rs, int rowNum) throws SQLException {

        ClientEntity clientEntity = new ClientEntity();
        clientEntity.setId(rs.getObject("id", UUID.class));
        clientEntity.setName(rs.getString("client_name"));
        clientEntity.setSurname(rs.getString("client_surname"));
        clientEntity.setBirthday(rs.getDate("birthday").toLocalDate());
        clientEntity.setGender(rs.getString("gender").charAt(0));
        clientEntity.setRegistrationDate(rs.getObject("registration_date", LocalDate.class));
        clientEntity.setAddressId(rs.getObject("address_id", UUID.class));
        return clientEntity;

    }
}
