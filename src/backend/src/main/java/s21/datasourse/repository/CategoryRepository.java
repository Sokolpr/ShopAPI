package s21.datasourse.repository;

import s21.domain.model.Address;
import s21.domain.model.Category;

import java.util.UUID;

public interface CategoryRepository {
    UUID save(Category category);

    Category getById(UUID id);

    Integer update(UUID id, String name);

    void deleteById(UUID id);

    boolean exist(String name);

    UUID getByName(String name);
}
