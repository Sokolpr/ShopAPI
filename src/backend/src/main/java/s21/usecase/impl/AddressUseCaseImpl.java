package s21.usecase.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import s21.service.shop.AddressService;
import s21.service.model.Address;
import s21.usecase.AddressUseCase;
import s21.usecase.mapper.AddressDtoMapper;
import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.response.AddressResponse;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddressUseCaseImpl implements AddressUseCase {
    private final AddressService addressService;

    @Override
    public UUID add(AddressCreateRequest request) {
        Address address = AddressDtoMapper.dtoToModel(request);
        return addressService.add(address);
    }

    @Override
    public AddressResponse getById(UUID id) {
        Address address = addressService.get(id);
        return AddressDtoMapper.modelToDto(address);
    }

    @Override
    public void delete(UUID id) {
        addressService.delete(id);
    }

    @Override
    public void update(UUID addressId, AddressCreateRequest request) {
        addressService.update(addressId,request.country(),request.city(),request.street());
    }

}
