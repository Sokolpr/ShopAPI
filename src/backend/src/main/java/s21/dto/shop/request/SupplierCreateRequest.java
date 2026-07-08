package s21.dto.shop.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.UUID;

@Schema(description = "Запрос на создание нового поставщика")
public record SupplierCreateRequest(

        @Schema(description = "Наименование компании-поставщика", example = "ООО 'ТехноСервис'")
        @NotBlank(message = "Название поставщика обязательно")
        @JsonProperty("name")
        String name,

        @Schema(description = "Уникальный ID адреса", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
        @NotNull(message = "ID адреса обязателен")
        @JsonProperty("address_id")
        UUID addressId,

        @Schema(description = "Контактный номер телефона", example = "+79991234567")
        @NotBlank(message = "Номер телефона обязателен")
        // Регулярное выражение для базовой проверки номера (можно адаптировать под свой формат)
        @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Некорректный формат номера телефона")
        @JsonProperty("phone_number")
        String phoneNumber
) {
}