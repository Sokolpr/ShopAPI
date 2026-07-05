package s21.usecase.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import s21.domain.service.ProductService;
import s21.usecase.ProductUseCase;
import s21.usecase.mapper.ProductDtoMapper;
import s21.web.dto.request.ProductCreateRequest;
import s21.web.dto.response.ProductResponse;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductUseCaseImpl implements ProductUseCase {
    private final ProductService productService;
    @Override
    public UUID add(ProductCreateRequest productCreateRequest) {
        var product = ProductDtoMapper.dtoToModel(productCreateRequest);
        return productService.add(product);
    }

    @Override
    public void delete(UUID id) {
        productService.delete(id);
    }

    @Override
    public Integer decrease(UUID id, Integer count) {
        return productService.decrease(id,count);
    }

    @Override
    public ProductResponse get(UUID id) {
        var product = productService.get(id);
        return ProductDtoMapper.modelToDto(product);
    }

    @Override
    public List<ProductResponse> getAll() {
        return productService.getAll().stream().map(ProductDtoMapper::modelToDto).toList();
    }

    @Override
    public Integer updatePrice(UUID id, Integer price) {
        return productService.updatePrice(id,price);
    }

    @Override
    public Integer appendStock(UUID id, Integer count) {
      return productService.appendStock(id,count);
    }
}
