package s21.service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Client {
    private UUID id;
    private String name;
    private String surname;
    private LocalDate birthday;
    private Character gender;
    private LocalDate registrationDate;
    private UUID addressId;
    @Builder
    public Client(String clientSurname, String clientName, LocalDate birthday, Character gender, UUID addressId) {
      this.id = UUID.randomUUID();
       this.surname = clientSurname;
        this.name = clientName;
        this.birthday = birthday;
        this.gender = gender;
        this.addressId = addressId;
       this. registrationDate = LocalDate.now();
    }


}
