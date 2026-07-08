package s21.dto.shop.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.util.UUID;

@Builder
@Schema(description = "Ответ с данными поставщика")
public record SupplierResponse(

        @Schema(description = "Уникальный идентификатор поставщика", example = "b2c3d4e5-f678-9012-3456-7890abcdef01")
        UUID id,

        @Schema(description = "Наименование компании-поставщика", example = "ООО 'ТехноСервис'")
        String name,

        @Schema(description = "Уникальный ID адреса поставщика", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
        @JsonProperty("address_id")
        UUID addressId,

        @Schema(description = "Контактный номер телефона поставщика", example = "+79991234567")
        @JsonProperty("phone_number")
        String phoneNumber
) {
}