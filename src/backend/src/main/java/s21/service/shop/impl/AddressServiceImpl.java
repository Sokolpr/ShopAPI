package s21.service.shop.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import s21.datasourse.repository.AddressRepository;
import s21.service.shop.AddressService;
import s21.service.model.Address;
import s21.exception.error.ResourceAlreadyExistException;
import s21.exception.error.ResourceNotFoundException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {
    private final AddressRepository addressRepository;

    @Override
    public UUID add(Address address) {
        if (addressRepository.exist(address)) {
            throw new ResourceAlreadyExistException("Такой адрес уже существует, id: " + addressRepository.getByName(address.getCountry(),address.getCity(),address.getStreet()) );
        }
        return addressRepository.save(address);
    }

    @Override
    public void update(UUID id, String country, String city, String street) {
        if (addressRepository.update(id, country, city, street) == 0) {
            throw new ResourceNotFoundException("Адрес с id " + id.toString() + " не существует");
        }
    }

    @Override
    public Address get(UUID id) {
        try {
            return addressRepository.getById(id);
        } catch (
                EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Адрес с id " + id.toString() + " не существует");
        }
    }

    @Override
    public void delete(UUID id) {
        addressRepository.deleteById(id);
    }

}
