package s21.usecase;


import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.request.SupplierCreateRequest;
import s21.dto.shop.response.SupplierResponse;

import java.util.List;
import java.util.UUID;

public interface SupplierUseCase {

    UUID add(SupplierCreateRequest supplierCreateRequest);

    void update(UUID id, AddressCreateRequest addressCreateRequest);

    void delete(UUID id);

    SupplierResponse get(UUID id);

    List<SupplierResponse> getAll();
}
