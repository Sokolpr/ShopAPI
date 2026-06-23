package s21.datasourse.entity;

import jakarta.persistence.*;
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
@Table(name = "images")
public class ImageEntity {
    @Id
    private UUID id;
    @Lob
    @Column(name = "image", columnDefinition = "bytea") // Указываем, что это bytea
    private byte[] image;
}
