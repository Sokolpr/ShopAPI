package s21.service.shop;



import s21.service.model.Address;

import java.util.UUID;

public interface AddressService {
    UUID add (Address address);

    void update(UUID id, String country,String city, String street);

    Address get(UUID id);

    void delete(UUID id);


}
