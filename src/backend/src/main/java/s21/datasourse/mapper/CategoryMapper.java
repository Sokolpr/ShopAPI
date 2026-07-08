package s21.datasourse.mapper;

import org.mapstruct.Mapper;
import s21.datasourse.entity.CategoryEntity;
import s21.service.model.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryEntity categoryToEntity(Category category);
    Category entityToCategory(CategoryEntity categoryEntity);

}
