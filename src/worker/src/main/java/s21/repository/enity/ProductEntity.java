package s21.repository.enity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "product")
public class ProductEntity {
    @Id
    private UUID id;
    private String name;
    @Column(name = "category_id")
    private UUID categoryId;
    @Column(name = "price", precision = 19, scale = 2)
    private BigDecimal price;
    @Column(name = "available_stock")
    private Integer availableStock;
    @Column(name = "last_update_date ")
    private LocalDate lastUpdateDate;
    @Column(name = "supplier_id")
    private UUID supplierId;
    @Column(name = "image_id")
    private UUID imageId;

}
