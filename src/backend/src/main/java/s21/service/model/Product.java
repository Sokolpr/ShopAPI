package s21.service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {
    private UUID id;
    private String name;
    private UUID categoryId;
    private BigDecimal price;
    private Integer availableStock;
    private LocalDate lastUpdateDate;
    private UUID supplierId;
    private UUID imageId;

    @Builder
    public Product(String name, UUID categoryId, BigDecimal price, Integer availableStock, LocalDate lastUpdateDate, UUID supplierId) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.categoryId = categoryId;
        this.price = price;
        this.availableStock = availableStock;
        this.lastUpdateDate = LocalDate.now();
        this.supplierId = supplierId;
    }
}
