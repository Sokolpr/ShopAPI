package s21.service.shop;



import s21.service.model.Category;

import java.util.UUID;

public interface CategoryService {
    UUID add(Category category);

    void update(UUID id, String name);

    Category get(UUID id);

    void delete(UUID id);
}
