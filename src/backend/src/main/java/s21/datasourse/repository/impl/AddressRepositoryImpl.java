package s21.datasourse.repository.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import s21.datasourse.mapper.AddressMapper;
import s21.datasourse.repository.AddressRepository;
import s21.datasourse.repository.rowmapper.AddressRowMapper;
import s21.service.model.Address;

import java.util.UUID;


@Repository
@RequiredArgsConstructor
public class AddressRepositoryImpl implements AddressRepository {
    private final NamedParameterJdbcTemplate template;
    private final AddressMapper addressMapper;
    private final AddressRowMapper rowMapper;

    @Override
    public UUID save(Address address) {
        var addressEntity = addressMapper.addressToEntity(address);
        String sql = "INSERT INTO address (id, country,city,street)" +
                "VALUES (:id,:country, :city,:street) " +
                "returning ID;";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("id", addressEntity.getId())
                .addValue("country", addressEntity.getCountry())
                .addValue("city", addressEntity.getCity())
                .addValue("street", addressEntity.getStreet());
        return template.queryForObject(sql, source, UUID.class);
    }

    @Override
    public Address getById(UUID id) {
        String sql = "SELECT * from address where address.id = :id;";
        SqlParameterSource source = new MapSqlParameterSource("id", id);
        var addressEntity = template.queryForObject(sql, source, rowMapper);
        return addressMapper.entityToAddress(addressEntity);

    }

    @Override
    public Integer update(UUID id, String country, String city, String street) {
        String sql = "UPDATE address set country=:country, city=:city, street=:street WHERE id=:id;";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("id", id)
                .addValue("country", country)
                .addValue("city", city)
                .addValue("street", street);
        return template.update(sql, source);
    }

    @Override
    public UUID getByName(String country, String city, String street) {
        String sql ="SELECT id from address where country=:country and city=:city and street=:street";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("country", country)
                .addValue("city", city)
                .addValue("street",street);
        return template.queryForObject(sql,source, UUID.class);
    }

    @Override
    public void deleteById(UUID id) {
        String sql = "DELETE FROM address WHERE id=:id;";
        SqlParameterSource source = new MapSqlParameterSource("id", id);
        template.update(sql, source);
    }

    @Override
    public Boolean exist(Address address) {
        var addressEntity = addressMapper.addressToEntity(address);
        String sql = "SELECT EXISTS(SELECT 1 FROM address WHERE country=:country AND city=:city AND street=:street); ";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("country", addressEntity.getCountry())
                .addValue("street", addressEntity.getStreet())
                .addValue("city", addressEntity.getCity());
        return  Boolean.TRUE.equals(template.queryForObject(sql, source, Boolean.class));
    }
}
