package s21.usecase.mapper;

import s21.domain.model.Category;
import s21.web.dto.request.CategoryCreateRequest;
import s21.web.dto.response.CategoryResponse;

public class CategoryDtoMapper {
    public static Category dtoToModel(CategoryCreateRequest request){
        return Category.builder().name(request.name()).build();
    }
    public static CategoryResponse modelToDto(Category category){
        return CategoryResponse.builder().id(category.getId()).name(category.getName()).build();

    }
}
