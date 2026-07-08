package s21.dto.shop.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.util.UUID;

@Builder
@Schema(description = "Ответ с данными категории")
public record CategoryResponse(

        @Schema(description = "Уникальный идентификатор категории", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
        UUID id,

        @Schema(description = "Название категории", example = "Электроника")
        String name
) {
}