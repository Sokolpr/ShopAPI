package s21.controller.shop;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s21.usecase.CategoryUseCase;
import s21.dto.shop.request.CategoryCreateRequest;
import s21.dto.shop.response.CategoryResponse;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/category") 
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Категории", description = "API для управления категориями продуктов")
@SecurityRequirement(name = "Bearer Authentication")
@SecurityRequirement(name = "JWT")
public class CategoryController {

    private final CategoryUseCase categoryUseCase;

    @Operation(summary = "Добавить категорию",
            description = "Создает новую категорию и возвращает ее ID.")
    @ApiResponse(responseCode = "200", description = "Категория успешно создана",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
            content = @Content(schema = @Schema(implementation = String.class)))
    @PostMapping()
    public ResponseEntity<String> addCategory(
            @Parameter(description = "Данные для создания категории")
            @Valid @RequestBody CategoryCreateRequest request
    ) {

        UUID categoryId = categoryUseCase.add(request);
        return ResponseEntity.ok("Добавлена новая категория, id: " + categoryId);
    }

    @Operation(summary = "Получить категорию по ID",
            description = "Возвращает информацию о категории по ее уникальному идентификатору.")
    @ApiResponse(responseCode = "200", description = "Категория успешно найдена",
            content = @Content(schema = @Schema(implementation = CategoryResponse.class))) // Указываем, что возвращается CategoryResponse
    @ApiResponse(responseCode = "404", description = "Категория не найдена")
    @GetMapping("/{id}") // GET /category/{id}
    public ResponseEntity<CategoryResponse> getCategory( // Уточнили тип ответа
                                                         @Parameter(description = "ID категории", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
                                                         @PathVariable UUID id
    ) {
        return ResponseEntity.ok(categoryUseCase.get(id)); // Предполагается, что get возвращает CategoryResponse
    }

    @Operation(summary = "Удалить категорию",
            description = "Удаляет категорию из системы по ее ID.")
    @ApiResponse(responseCode = "200", description = "Категория успешно удалена")
    @ApiResponse(responseCode = "404", description = "Категория не найдена")
    @DeleteMapping("/{id}") // DELETE /category/{id}
    public ResponseEntity<String> deleteCategory(
            @Parameter(description = "ID категории для удаления", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
            @PathVariable UUID id // Перенесли ID в PathVariable
    ) {
        categoryUseCase.delete(id);
        return ResponseEntity.ok("Категория удалена");
    }

    @Operation(summary = "Обновить категорию",
            description = "Изменяет название существующей категории.")
    @ApiResponse(responseCode = "200", description = "Категория успешно обновлена")
    @ApiResponse(responseCode = "404", description = "Категория не найдена")
    @ApiResponse(responseCode = "400", description = "Некорректные данные запроса")
    @PutMapping("/{id}") // PUT /category/{id}
    public ResponseEntity<String> updateCategory(
            @Parameter(description = "ID категории для обновления", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
            @PathVariable UUID id, // ID из PathVariable
            @Parameter(description = "Новое название категории")
            @Valid @RequestBody CategoryCreateRequest request // Передали данные в @RequestBody и добавили @Valid
            // Если вам нужно передавать только имя, а не весь DTO, то
            // @Parameter(description = "Новое название категории")
            // @Valid @RequestBody String name // для принятия String в теле запроса
    ) {
        categoryUseCase.update(id, request.name()); // Предполагается, что useCase.update принимает UUID и CategoryCreateRequest
        return ResponseEntity.ok("Категория обновлена");
    }


}