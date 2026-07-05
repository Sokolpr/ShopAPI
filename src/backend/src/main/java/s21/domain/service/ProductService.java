package s21.domain.service;


import s21.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    UUID add(Product product);

    void delete(UUID id);

    Integer decrease(UUID id, Integer count);

    Product get(UUID id);

    List<Product> getAll();

    Integer updatePrice(UUID id, Integer price);

    Integer appendStock(UUID id, Integer count);
}
