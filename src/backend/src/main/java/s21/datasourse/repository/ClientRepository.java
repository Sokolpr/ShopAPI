package s21.datasourse.repository;


import s21.service.model.Client;

import java.util.List;
import java.util.UUID;

public interface ClientRepository {
    UUID save(Client client);

    Client getById(UUID id);

    Integer update(UUID clientId, UUID addressId);

    void delete(UUID id);

    Client getByFIO(String name, String surname);

    List<Client> getAll(Integer limit, Integer offset);

}
