package s21.usecase.mapper;

import s21.service.model.Address;
import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.response.AddressResponse;

public class AddressDtoMapper {
    public static Address dtoToModel(AddressCreateRequest dto){
        return Address.builder()
                .city(dto.city())
                .country(dto.country())
                .street(dto.street())
                .build();
    }

    public static AddressResponse modelToDto(Address address){
        return AddressResponse.builder()
                .id(address.getId())
                .country(address.getCountry())
                .city(address.getCity())
                .street(address.getStreet())
                .build();
    }
}
