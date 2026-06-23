package s21.datasourse.repository;

import s21.domain.model.Client;
import s21.domain.model.Supplier;

import java.util.List;
import java.util.UUID;

public interface SupplierRepository {

    UUID save(Supplier supplier);

    Supplier get(UUID id);

    void delete(UUID id);

    List<Supplier> getAll();

    Boolean exist (String phone);
}
