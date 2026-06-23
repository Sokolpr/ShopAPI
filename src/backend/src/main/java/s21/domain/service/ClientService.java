package s21.domain.service;

import s21.domain.model.Client;

import java.util.List;
import java.util.UUID;


public interface ClientService {

    Client get(UUID clientId);

    UUID add(Client client);

    void delete(UUID id);

    Client getClientByFIO(String name, String surname);

    void updateClientAddress(UUID clientId, UUID addressId);

    List<Client> getAll(Integer limit, Integer offset);
}
