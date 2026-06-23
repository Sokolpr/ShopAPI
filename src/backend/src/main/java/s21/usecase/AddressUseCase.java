package s21.usecase;

import s21.web.dto.request.AddressCreateRequest;
import s21.web.dto.response.AddressResponse;

import java.util.UUID;

public interface AddressUseCase {

    UUID add(AddressCreateRequest request);

    AddressResponse getById(UUID id);

    void delete(UUID id);

    void update(UUID addressId, AddressCreateRequest request);
}
