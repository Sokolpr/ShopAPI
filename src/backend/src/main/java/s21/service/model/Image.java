package s21.service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Image {
    private UUID id;
    private byte[] image;

    public Image(byte[] imageBytes) {
        this.id = UUID.randomUUID();
        this.image = imageBytes;
    }
}
