package s21.domain.service;


import s21.domain.model.Supplier;


import java.util.List;
import java.util.UUID;

public interface SupplierService {

    UUID add(Supplier supplier);

    void delete(UUID id);

    Supplier get(UUID id);

    List<Supplier> getAll();
}
