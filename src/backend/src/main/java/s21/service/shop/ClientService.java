package s21.service.shop;


import s21.service.model.Client;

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
