package s21.dto.shop.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;


@Schema(description = "Запрос на создание или обновление категории")
public record CategoryCreateRequest(

        @Schema(description = "Название категории", example = "Электроника")
        @NotBlank(message = "Название категории не может быть пустым")
        @JsonProperty("name")
        String name
) {
}