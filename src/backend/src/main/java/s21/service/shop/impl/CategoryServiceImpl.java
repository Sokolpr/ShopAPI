package s21.service.shop.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import s21.datasourse.repository.CategoryRepository;
import s21.service.shop.CategoryService;
import s21.service.model.Category;
import s21.exception.error.ResourceAlreadyExistException;
import s21.exception.error.ResourceNotFoundException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public UUID add(Category category) {
        if (categoryRepository.exist(category.getName())) {
            throw new ResourceAlreadyExistException("Такая категория уже существует id: " + categoryRepository.getByName(category.getName()));
        }
        return categoryRepository.save(category);
    }

    @Override
    public void update(UUID id, String name) {
        if (categoryRepository.update(id, name) == 0) {
            throw new ResourceNotFoundException("Такой категории не существует");
        }
    }

    @Override
    public Category get(UUID id) {
        try {
            return categoryRepository.getById(id);
        } catch (
                EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Категория с id " + id.toString() + " не существует");
        }
    }

    @Override
    public void delete(UUID id) {
        categoryRepository.deleteById(id);
    }
}
