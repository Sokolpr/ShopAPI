package s21.datasourse.mapper;

import org.mapstruct.Mapper;
import s21.datasourse.entity.SupplierEntity;
import s21.service.model.Supplier;

@Mapper(componentModel = "spring")
public interface SupplierMapper {
    SupplierEntity supplierToEntity(Supplier supplier);
    Supplier entityToSupplier(SupplierEntity supplierEntity);

}

