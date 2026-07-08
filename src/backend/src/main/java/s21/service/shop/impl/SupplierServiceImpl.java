package s21.service.shop.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import s21.datasourse.repository.SupplierRepository;
import s21.service.shop.SupplierService;
import s21.service.model.Supplier;
import s21.exception.error.ResourceAlreadyExistException;
import s21.exception.error.ResourceNotFoundException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor

public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository supplierRepository;

    @Override
    public UUID add(Supplier supplier) {
        if (supplierRepository.exist(supplier.getPhoneNumber())){
            throw new ResourceAlreadyExistException("К этому номеру привязан другой поставщик");
        }
        return supplierRepository.save(supplier);
    }

    @Override
    public void delete(UUID id) {
        supplierRepository.delete(id);
    }

    @Override
    public Supplier get(UUID id) {
        try {
            return supplierRepository.get(id);
        } catch (
                EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Поставщика с id " + id.toString() + " не существует");
        }
    }

    @Override
    public List<Supplier> getAll() {
        return supplierRepository.getAll();
    }
}
