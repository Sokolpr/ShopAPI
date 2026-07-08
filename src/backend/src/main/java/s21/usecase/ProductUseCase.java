package s21.usecase;


import s21.dto.shop.request.ProductCreateRequest;
import s21.dto.shop.response.ProductResponse;

import java.util.List;
import java.util.UUID;

public interface ProductUseCase {
    UUID add(ProductCreateRequest productCreateRequest);

    void delete(UUID id);

    Integer decrease(UUID id, Integer count);

    ProductResponse get(UUID id);

    List<ProductResponse> getAll();

    Integer updatePrice(UUID id, Integer price);

    Integer appendStock(UUID id, Integer count);
}
