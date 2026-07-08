package s21.dto.shop.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;


@Builder
@Schema(description = "Ответ с данными клиента")
public record ClientResponse(

        @Schema(description = "Уникальный идентификатор клиента", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
        @JsonProperty("id")
        UUID id,

        @Schema(description = "Имя клиента", example = "Иван")
        @JsonProperty("client_name")
        String name,

        @Schema(description = "Фамилия клиента", example = "Иванов")
        @JsonProperty("client_surname")
        String surname,

        @Schema(description = "Дата рождения", example = "1995-10-25")
        @JsonProperty("birthday")
        LocalDate birthday,

        @Schema(description = "Пол клиента (M - мужской, F - женский, O - другой)", example = "M")
        @JsonProperty("gender")
        Character gender,

        @Schema(description = "Дата регистрации", example = "2023-01-01")
        @JsonProperty("registration_date")
        LocalDate registrationDate,

        @Schema(description = "Уникальный ID адреса клиента", example = "b2c3d4e5-f678-9012-3456-7890abcdef01")
        @JsonProperty("address_id")
        UUID addressId
) {
}