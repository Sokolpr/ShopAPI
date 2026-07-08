package s21.dto.shop.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;


@Schema(description = "Запрос на создание или обновление адреса")
public record AddressCreateRequest(

        @Schema(description = "Страна", example = "Россия")
        @NotBlank(message = "Страна не может быть пустой")
        @JsonProperty("country")
        String country,

        @Schema(description = "Город", example = "Москва")
        @NotBlank(message = "Город не может быть пустой")
        @JsonProperty("city")
        String city,

        @Schema(description = "Улица", example = "Ленина")
        @NotBlank(message = "Улица не может быть пустой")
        @JsonProperty("street")
        String street
) {
}