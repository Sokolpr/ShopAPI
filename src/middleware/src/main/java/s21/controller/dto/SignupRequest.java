package s21.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Запрос регистрации")
public record SignupRequest(
        @Schema(description = "Логин", example = "user")
        @NotBlank(message = "Логин не может быть пустой")
        String login,


        @Schema(description = "Имя", example = "name")
        @NotBlank(message = "Имя не может быть пустой")
        String name,
        @Schema(description = "Фамилия", example = "surname")
        @NotBlank(message = "Фамилия не может быть пустой")
        String surname,

        @Schema(description = "Пароль", example = "password")
        @NotBlank(message = "Пароль не может быть пустой")
        String password,

        @Schema(description = "Телефонный номер", example = "77777777777")
        @NotBlank(message = "Номер не может быть пустой")
        @JsonProperty("phone_number")
        String phoneNumber,

        @Schema(description = "Почта", example = "user@user.user")
        @NotBlank(message = "Почта не может быть пустой")
        String email
) {
}
