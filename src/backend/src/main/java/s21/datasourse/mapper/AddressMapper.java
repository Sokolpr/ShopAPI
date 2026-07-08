package s21.datasourse.mapper;

import org.mapstruct.Mapper;
import s21.datasourse.entity.AddressEntity;
import s21.service.model.Address;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressEntity addressToEntity(Address address);
    Address entityToAddress(AddressEntity addressEntity);

}
