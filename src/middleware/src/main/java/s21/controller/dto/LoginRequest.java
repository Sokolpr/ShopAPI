package s21.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Запрос авторизации")
public record LoginRequest(
        @Schema(description = "Логин", example = "user")
        @NotBlank(message = "Логин не может быть пустой")
        String login,

        @Schema(description = "Пароль", example = "password1")
        @NotBlank(message = "Логин не может быть пустой")
        String password
) {
}
