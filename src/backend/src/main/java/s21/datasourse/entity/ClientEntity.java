package s21.datasourse.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "client")
public class ClientEntity {
    @Id
    private UUID id;
    @Column(name = "client_name")
    private String name;
    @Column(name = "client_surname")
    private String surname;
    private LocalDate birthday;
    private Character gender;
    @Column(name = "registration_date")
    private LocalDate registrationDate;
    @Column(name = "address_id")
    private UUID addressId;
}
