package s21.controller.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;


@Schema(description = "Ответ авторизации")
public record JwtResponse(

        @Schema(description = "Access токен")
                @JsonProperty("access_token")
        String accessToken,

        @Schema(description = "Refresh токен")
        @JsonProperty("refresh_token")
        String refreshToken,

        @Schema(description = "Тип токена", example = "Bearer ")
        String type) {

}
