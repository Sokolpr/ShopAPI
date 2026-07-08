package s21.usecase;

import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.response.AddressResponse;

import java.util.UUID;

public interface AddressUseCase {

    UUID add(AddressCreateRequest request);

    AddressResponse getById(UUID id);

    void delete(UUID id);

    void update(UUID addressId, AddressCreateRequest request);
}
