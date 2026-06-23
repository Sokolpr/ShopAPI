package s21.domain.service;


import s21.domain.model.Category;

import java.util.UUID;

public interface CategoryService {
    UUID add(Category category);

    void update(UUID id, String name);

    Category get(UUID id);

    void delete(UUID id);
}
