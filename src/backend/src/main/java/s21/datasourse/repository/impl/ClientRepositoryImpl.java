package s21.datasourse.repository.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;
import s21.datasourse.mapper.ClientMapper;
import s21.datasourse.repository.ClientRepository;
import s21.datasourse.repository.rowmapper.ClientRowMapper;
import s21.service.model.Client;

import java.util.List;
import java.util.UUID;


@Repository
@RequiredArgsConstructor
public class ClientRepositoryImpl implements ClientRepository {
    private final NamedParameterJdbcTemplate template;
    private final ClientMapper clientMapper;
    private final ClientRowMapper rowMapper;

    @Override
    public UUID save(Client client) {
        var clientEntity = clientMapper.clientToEntity(client);
        String sql = "insert into client (id, client_name, client_surname,birthday,gender,registration_date,address_id) values " +
                "(:id, :name, :surname, :birthday,:gender, :registrationDate, :addressId) returning id;";
        SqlParameterSource source = new MapSqlParameterSource("id",clientEntity.getId())
                .addValue("name",clientEntity.getName())
                .addValue("surname", clientEntity.getSurname())
                .addValue("birthday",clientEntity.getBirthday())
                .addValue("gender",clientEntity.getGender())
                .addValue("registrationDate", clientEntity.getRegistrationDate())
                .addValue("addressId", clientEntity.getAddressId());
        return template.queryForObject(sql,source, UUID.class);
    }

    @Override
    public Client getById(UUID id) {
        String sql = "select * from client where id:=id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        var clientEntity = template.queryForObject(sql,source,rowMapper);
        return clientMapper.entityToClient(clientEntity);
    }

    @Override
    public Integer update(UUID clientId, UUID addressId) {
    String sql = "update  client set address_id=:addressId where id=:id;";
    SqlParameterSource source = new MapSqlParameterSource("id",clientId)
            .addValue("addressId", addressId);
    return template.update(sql,source);
    }

    @Override
    public void delete(UUID id) {
        String sql = "delete from client where id = :id;";
        SqlParameterSource source = new MapSqlParameterSource("id",id);
        template.update(sql,source);
    }

    @Override
    public Client getByFIO(String name, String surname) {
        String sql = "select * from client where client_name = :name and client_surname=:surname;";
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("name",name)
                .addValue("surname",surname);
        var clientEntity = template.queryForObject(sql,source,rowMapper);
        return clientMapper.entityToClient(clientEntity);
    }

    @Override
    public List<Client> getAll(Integer limit, Integer offset) {
        String sql = "SELECT * FROM client ORDER BY registration_date ASC LIMIT :limit OFFSET :offset;"; // Лучше добавить ORDER BY для предсказуемости
        SqlParameterSource source = new MapSqlParameterSource()
                .addValue("limit", limit)
                .addValue("offset", offset);
        var list = template.query(sql,source,rowMapper);
        return list.stream()
                .map (clientMapper::entityToClient)
                .toList();
    }
}
