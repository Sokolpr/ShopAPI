package s21.datasourse.repository.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import s21.datasourse.mapper.SupplierMapper;
import s21.datasourse.repository.SupplierRepository;
import s21.datasourse.repository.rowmapper.SupplierRowMapper;
import s21.service.model.Supplier;

import java.util.List;
import java.util.UUID;


@Repository
@RequiredArgsConstructor
public class SupplierRepositoryImpl implements SupplierRepository {
    private final NamedParameterJdbcTemplate template;
    private final SupplierMapper supplierMapper;
    private final SupplierRowMapper rowMapper;

    @Override
    public UUID save(Supplier supplier) {
        var supplierEntity = supplierMapper.supplierToEntity(supplier);
        String sql = "insert into supplier (id, name,address_id,phone_number) Values (:id,:name, :addressId,:phoneNumber) returning id;";
        SqlParameterSource source = new MapSqlParameterSource("id", supplierEntity.getId())
                .addValue("name",supplierEntity.getName())
                .addValue("addressId", supplierEntity.getAddressId())
                .addValue("phoneNumber",supplierEntity.getPhoneNumber());
        return template.queryForObject(sql,source, UUID.class);
    }

    @Override
    public Supplier get(UUID id) {
        String sql = "select * from supplier where id=:id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        var entitySupplier=template.queryForObject(sql,source, rowMapper);
        return supplierMapper.entityToSupplier(entitySupplier);
    }



    @Override
    public void delete(UUID id) {
        String sql = "DELETE from supplier where id:=id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        template.update(sql,source);
    }

    @Override
    public List<Supplier> getAll() {
        String sql = "SELECT * from supplier;";
        var list = template.query(sql,rowMapper);
        return list.stream()
                .map(supplierMapper::entityToSupplier)
                .toList();
    }

    @Override
    public Boolean exist(String phone) {
        String sql = "SELECT EXISTS(SELECT 1 FROM supplier WHERE phone_number=:phone);";
        SqlParameterSource source = new MapSqlParameterSource("phone",phone);
        return template.queryForObject(sql,source, Boolean.class);
    }
}
