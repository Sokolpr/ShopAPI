package s21.dto.shop.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;
@Builder
@Schema(description = "Ответ с данными товара")
public record ProductResponse(

        @Schema(description = "Уникальный идентификатор товара", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
        UUID id,

        @Schema(description = "Название товара", example = "Ноутбук XYZ")
        String name,

        @Schema(description = "ID категории товара", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
        UUID categoryId,

        @Schema(description = "Цена товара", example = "1200.50")
        @JsonProperty("price")
        Double price,

        @Schema(description = "Доступное количество на складе", example = "15")
        @JsonProperty("available_stock") // Убрал пробел в конце
        Integer availableStock,

        @Schema(description = "Дата последнего обновления информации о товаре", example = "2023-10-27")
        @JsonProperty("last_update_date") // Убрал пробел в конце
        LocalDate lastUpdateDate,

        @Schema(description = "ID поставщика товара", example = "b2c3d4e5-f678-9012-3456-7890abcdef01")
        @JsonProperty("supplier_id")
        UUID supplierId,

        @Schema(description = "ID основного изображения товара", example = "c3d4e5f6-7890-1234-5678-90abcdef0123")
        @JsonProperty("image_id")
        UUID imageId
) {
}