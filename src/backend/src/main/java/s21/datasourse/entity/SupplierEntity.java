package s21.datasourse.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "supplier")
public class SupplierEntity {
    @Id
    private UUID id;
    private String name;
    @Column(name = "address_id")
    private UUID addressId;
    @Column(name = "phone_number")
    private String phoneNumber;
}
