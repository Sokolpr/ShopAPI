package s21.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Запрос восстановления пароля")

public record ResetPasswordRequest(
        @Schema(description = "Логин", example = "user")
        String login
) {
}
