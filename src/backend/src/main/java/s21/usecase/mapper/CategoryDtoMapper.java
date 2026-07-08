package s21.usecase.mapper;

import s21.service.model.Category;
import s21.dto.shop.request.CategoryCreateRequest;
import s21.dto.shop.response.CategoryResponse;

public class CategoryDtoMapper {
    public static Category dtoToModel(CategoryCreateRequest request){
        return Category.builder().name(request.name()).build();
    }
    public static CategoryResponse modelToDto(Category category){
        return CategoryResponse.builder().id(category.getId()).name(category.getName()).build();

    }
}
