package s21.web.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

@Schema(description = "Запрос на создание нового клиента")
public record ClientCreateRequest(

        @Schema(description = "Имя клиента", example = "Иван")
        @NotBlank(message = "Имя клиента обязательно")
        @JsonProperty("client_name")
        String name,

        @Schema(description = "Фамилия клиента", example = "Иванов")
        @NotBlank(message = "Фамилия клиента обязательна")
        @JsonProperty("client_surname")
        String surname,

        @Schema(description = "Дата рождения", example = "1995-10-25")
        @NotNull(message = "Дата рождения обязательна")
        @JsonProperty("birthday")
        LocalDate birthday,

        @Schema(description = "Пол клиента (M - мужской, F - женский)", example = "M")
        @JsonProperty("gender")
        Character gender,

        @Schema(description = "Дата регистрации", example = "2023-01-01")
        @NotNull(message = "Дата регистрации обязательна")
        @JsonProperty("registration_date")
        LocalDate registrationDate,

        @Schema(description = "Адрес клиента")
        @Valid // Важно! Чтобы валидация сработала внутри AddressCreateRequest
        @NotNull(message = "Адрес обязателен")
        @JsonProperty("address")
        AddressCreateRequest address
) {
}