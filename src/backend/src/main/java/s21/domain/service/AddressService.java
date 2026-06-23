package s21.domain.service;


import s21.domain.model.Address;
import s21.domain.model.Category;

import java.util.Optional;
import java.util.UUID;

public interface AddressService {
    UUID add (Address address);

    void update(UUID id, String country,String city, String street);

    Address get(UUID id);

    void delete(UUID id);


}
