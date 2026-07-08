package s21.service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Category {
    private UUID id;
    private String name;

    @Builder
    public Category(String name) {
        this.id=UUID.randomUUID();
        this.name = name;
    }
}
