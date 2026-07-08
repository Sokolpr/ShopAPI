package s21.service.shop;




import s21.service.model.Supplier;

import java.util.List;
import java.util.UUID;

public interface SupplierService {

    UUID add(Supplier supplier);

    void delete(UUID id);

    Supplier get(UUID id);

    List<Supplier> getAll();
}
