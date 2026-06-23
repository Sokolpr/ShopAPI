package s21.repository.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true)
    private String login;
    private String name;
    private String surname;
    @Column(name = "phone_number")
    private String phoneNumber;
    private String email;
    private String password;
    private String roles;

    @Builder
    public UserEntity(String password, String email, String phoneNumber, String surname, String name, String login) {
        id=UUID.randomUUID();
        this.password = password;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.surname = surname;
        this.name = name;
        this.login = login;
        this.roles = "User";
    }
}
