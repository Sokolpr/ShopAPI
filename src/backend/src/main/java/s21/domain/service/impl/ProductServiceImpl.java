package s21.domain.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import s21.datasourse.repository.ProductRepository;
import s21.domain.model.Product;
import s21.domain.service.ProductService;
import s21.web.exception.DecreaseException;
import s21.web.exception.ResourceNotFoundException;

import javax.crypto.DecapsulateException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public UUID add(Product product) {
        return productRepository.save(product);
    }

    @Override
    public void delete(UUID id) {
        productRepository.delete(id);
    }

    @Override
    @Transactional
    public Integer decrease(UUID id, Integer count) {
        var product = get(id);
        if (product.getAvailableStock()-count<0){
            throw new DecreaseException("Максимальное возможное кол-во товара: "+ product.getAvailableStock());
        }
        return productRepository.decreaseCount(id,count);
    }

    @Override
    public Product get(UUID id) {
        try {
            return productRepository.get(id);
        } catch (
                EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Товара с id " + id.toString() + " не существует");
        }
    }

    @Override
    public List<Product> getAll() {
        return productRepository.getAll();
    }

    @Override
    public Integer updatePrice(UUID id, Integer price) {
        var product = get(id);
        if (price<0){
            throw new DecreaseException("Цена не может быть меньше 0");
        }
        return productRepository.updatePrice(id,price);
    }

    @Override
    public Integer appendStock(UUID id, Integer count) {
        return productRepository.appendStock(id,count);
    }
}
