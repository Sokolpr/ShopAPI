package s21.usecase;


import s21.dto.shop.request.CategoryCreateRequest;
import s21.dto.shop.response.CategoryResponse;

import java.util.UUID;

public interface CategoryUseCase {
    UUID add(CategoryCreateRequest request);

    void update(UUID id, String name);

    CategoryResponse get(UUID id);

    void delete(UUID id);
}
