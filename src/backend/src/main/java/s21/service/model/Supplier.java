package s21.service.model;


import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Supplier {
    private UUID id;
    private String name;
    private UUID addressId;
    private String phoneNumber;

    @Builder
    public Supplier(String phoneNumber, UUID addressId, String name) {
        this.id = UUID.randomUUID();
        this.phoneNumber = phoneNumber;
        this.addressId = addressId;
        this.name = name;
    }

}
