package s21.usecase.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import s21.domain.model.Supplier;
import s21.domain.service.AddressService;
import s21.domain.service.SupplierService;
import s21.usecase.SupplierUseCase;
import s21.usecase.mapper.SupplierDtoMapper;
import s21.web.dto.request.AddressCreateRequest;
import s21.web.dto.request.SupplierCreateRequest;
import s21.web.dto.response.SupplierResponse;

import java.util.List;
import java.util.UUID;


@RequiredArgsConstructor
@Service
public class SupplierUseCaseImpl implements SupplierUseCase {
    private final SupplierService supplierService;
    private final AddressService addressService;

    @Override
    public UUID add(SupplierCreateRequest supplierCreateRequest) {
        Supplier supplier = SupplierDtoMapper.dtoToModel(supplierCreateRequest);
        return supplierService.add(supplier);
    }

    @Override
    public void update(UUID id, AddressCreateRequest request) {
    var supplier = supplierService.get(id);
    addressService.update(supplier.getId(),request.country(), request.city(), request.street());
    }

    @Override
    public void delete(UUID id) {
        supplierService.delete(id);
    }

    @Override
    public SupplierResponse get(UUID id) {
        Supplier supplier = supplierService.get(id);
        return SupplierDtoMapper.modelToDto(supplier);
    }

    @Override
    public List<SupplierResponse> getAll() {
        return supplierService.getAll().stream().map(SupplierDtoMapper::modelToDto).toList();
    }
}
