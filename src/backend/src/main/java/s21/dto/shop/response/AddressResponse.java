package s21.dto.shop.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.util.UUID;

@Builder
@Schema(description = "Ответ с данными адреса")
public record AddressResponse(

        @Schema(description = "Уникальный ID адреса", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
        UUID id,

        @Schema(description = "Страна", example = "Россия")
        String country,

        @Schema(description = "Город", example = "Москва")
        String city,

        @Schema(description = "Улица", example = "Ленина")
        String street
) {
}