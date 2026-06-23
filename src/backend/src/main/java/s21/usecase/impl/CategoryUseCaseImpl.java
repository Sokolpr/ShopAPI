package s21.usecase.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import s21.domain.model.Category;
import s21.domain.service.CategoryService;
import s21.usecase.CategoryUseCase;
import s21.usecase.mapper.CategoryDtoMapper;
import s21.web.dto.request.CategoryCreateRequest;
import s21.web.dto.response.CategoryResponse;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryUseCaseImpl implements CategoryUseCase {
    private final CategoryService categoryService;
    @Override
    public UUID add(CategoryCreateRequest request) {
        var category = CategoryDtoMapper.dtoToModel(request);
        return categoryService.add(category);
    }

    @Override
    public void update(UUID id, String name) {
        categoryService.update(id,name);
    }

    @Override
    public CategoryResponse get(UUID id) {
        return null;
    }

    @Override
    public void delete(UUID id) {

    }
}
