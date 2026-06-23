package s21.datasourse.mapper;

import org.mapstruct.Mapper;
import s21.datasourse.entity.ImageEntity;
import s21.datasourse.entity.ProductEntity;
import s21.domain.model.Image;
import s21.domain.model.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductEntity productToEntity(Product product);
    Product entityToProduct(ProductEntity productEntity);

}

