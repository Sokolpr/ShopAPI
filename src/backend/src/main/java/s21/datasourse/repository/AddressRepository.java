package s21.datasourse.repository;

import org.springframework.dao.EmptyResultDataAccessException;
import s21.domain.model.Address;

import java.util.UUID;

public interface AddressRepository {
    UUID save(Address address);

    Address getById(UUID id) ;

    Integer update(UUID id, String country, String city, String street);

    void deleteById(UUID id);

    Boolean exist(Address address);

    UUID getByName(String country, String city, String street);
}
