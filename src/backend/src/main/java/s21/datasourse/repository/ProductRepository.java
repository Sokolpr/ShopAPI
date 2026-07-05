package s21.datasourse.repository;

import s21.domain.model.Client;
import s21.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface ProductRepository {

    UUID save(Product product);

    Product get(UUID id);


    void delete(UUID id);

    Integer decreaseCount(UUID id, Integer count);

    List<Product> getAll();

    Integer updatePrice(UUID id, Integer price);

    Integer appendStock(UUID id, Integer count);
}
