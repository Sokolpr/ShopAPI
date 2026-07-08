package s21.usecase.mapper;

import s21.service.model.Supplier;
import s21.dto.shop.request.SupplierCreateRequest;
import s21.dto.shop.response.SupplierResponse;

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
