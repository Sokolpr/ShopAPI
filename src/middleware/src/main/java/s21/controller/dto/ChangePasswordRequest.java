package s21.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema (description = "Запрос на изменение пароля")
public record ChangePasswordRequest(
        @Schema(description = "Логин", example = "user")
        @NotBlank(message = "Логин не может быть пустой")
        @JsonProperty("login")
        String login,

        @Schema(description = "Старый пароль", example = "password1")
        @NotBlank(message = "Пароль не может быть пустым")
        @JsonProperty("old_password")
        String oldPassword,

        @Schema(description = "Новый пароль", example = "password2")
        @NotBlank(message = "Пароль не может быть пустым")
        @JsonProperty("new_password")
        String newPassword
) {

}
