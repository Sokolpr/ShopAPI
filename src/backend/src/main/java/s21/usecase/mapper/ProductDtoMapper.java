package s21.usecase.mapper;

import s21.service.model.Product;
import s21.dto.shop.request.ProductCreateRequest;
import s21.dto.shop.response.ProductResponse;

import java.math.BigDecimal;

public class ProductDtoMapper {
    public static Product dtoToModel(ProductCreateRequest request){
        return Product.builder()
                .name(request.name())
                .categoryId(request.categoryId())
                .price(BigDecimal.valueOf(request.price()))
                .availableStock(request.availableStock())
                .supplierId(request.supplierId())
                .build();
    }

    public static ProductResponse modelToDto(Product product){
        return ProductResponse.builder()
                .id(product.getId())
                .categoryId(product.getCategoryId())
                .name(product.getName())
                .price(product.getPrice().doubleValue())
                .lastUpdateDate(product.getLastUpdateDate())
                .availableStock(product.getAvailableStock())
                .supplierId(product.getSupplierId())
                .build();
    }

}
