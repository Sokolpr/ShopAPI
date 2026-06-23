package s21.repository;

import java.util.List;
import java.util.UUID;

public interface ProductRepository {
    List<UUID> getAllIdOfProduct();

    int getPriceForProductById(UUID id);

    int getCountForProductById(UUID id);
}
