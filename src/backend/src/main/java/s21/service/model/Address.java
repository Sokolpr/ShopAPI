package s21.service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    private UUID id;
    private String country;
    private String city;
    private String street;

    @Builder
    public Address(String street, String city, String country) {
       this. id = UUID.randomUUID();
        this.street = street;
        this.city = city;
        this.country = country;
    }

    public void update(String street, String city, String country){
        this.street = street;
        this.city = city;
        this.country = country;
    }
}
