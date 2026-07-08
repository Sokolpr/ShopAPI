package s21.dto.shop.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;


@Schema(description = "Запрос на создание или обновление товара")
public record ProductCreateRequest(

        @Schema(description = "Название товара", example = "Ноутбук XYZ")
        @NotBlank(message = "Название товара обязательно")
        @JsonProperty("name")
        String name,

        @Schema(description = "ID категории, к которой относится товар", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
        @NotNull(message = "ID категории обязателен")
        @JsonProperty("category_id") // Добавил _ для соответствия JSON, если нужно
        UUID categoryId,

        @Schema(description = "Цена товара", example = "1200.50")
        @NotNull(message = "Цена товара обязательна")
        @Min(value = 0, message = "Цена не может быть отрицательной")
        @JsonProperty("price")
        Double price,

        @Schema(description = "Доступное количество на складе", example = "15")
        @NotNull(message = "Наличие на складе обязательно")
        @Min(value = 0, message = "Количество на складе не может быть отрицательным")
        @JsonProperty("available_stock") // Исправил пробел в имени поля
        Integer availableStock,

        @Schema(description = "ID поставщика товара", example = "b2c3d4e5-f678-9012-3456-7890abcdef01")
        @NotNull(message = "ID поставщика обязателен")
        @JsonProperty("supplier_id")
        UUID supplierId
) {
}