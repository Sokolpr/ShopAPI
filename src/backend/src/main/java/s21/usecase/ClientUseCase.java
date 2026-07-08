package s21.usecase;

import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.request.ClientCreateRequest;
import s21.dto.shop.response.ClientResponse;

import java.util.List;
import java.util.UUID;


public interface ClientUseCase {

    UUID add(ClientCreateRequest clientCreateRequest);

    void delete(UUID id);

    ClientResponse getByFIO(String name, String surname);

    void updateClientAddress(UUID id, AddressCreateRequest addressCreateRequest);

    List<ClientResponse> getAll(Integer limit, Integer offset);
}
