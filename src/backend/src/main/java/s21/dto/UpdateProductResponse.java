package s21.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateProductResponse(
        UUID id,
        String name,
        BigDecimal price,
        Integer availableStock,
        byte [] image
) {
    public UpdateProductResponse() {
    }
}
