package s21.usecase.mapper;

import s21.domain.model.Address;
import s21.domain.model.Supplier;
import s21.web.dto.request.AddressCreateRequest;
import s21.web.dto.request.SupplierCreateRequest;
import s21.web.dto.response.AddressResponse;
import s21.web.dto.response.SupplierResponse;

import java.util.UUID;

public class SupplierDtoMapper {
    public static Supplier dtoToModel(SupplierCreateRequest dto ){
        return Supplier.builder()
                .name(dto.name())
                .addressId(dto.addressId())
                .phoneNumber(dto.phoneNumber())
                .build();
    }

    public static SupplierResponse modelToDto(Supplier supplier){
        return SupplierResponse.builder()
                .id(supplier.getId())
                .addressId(supplier.getAddressId())
                .phoneNumber(supplier.getPhoneNumber())
                .name(supplier.getName())
                .build();
    }
}
