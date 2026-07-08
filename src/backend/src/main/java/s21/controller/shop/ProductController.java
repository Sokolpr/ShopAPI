package s21.controller.shop;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s21.dto.shop.request.ProductCreateRequest;
import s21.usecase.ProductUseCase;
import s21.dto.shop.response.ProductResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
@Tag(name = "Товары", description = "API для управления товарами")
@SecurityRequirement(name = "Bearer Authentication")
@SecurityRequirement(name = "JWT")

public class ProductController {

    private final ProductUseCase productUseCase;

    @Operation(summary = "Добавить товар",
            description = "Создает новый товар в системе.")
    @ApiResponse(responseCode = "200", description = "Товар успешно создан",
            content = @Content(schema = @Schema(implementation = String.class))) // Возвращает ID товара
    @ApiResponse(responseCode = "400", description = "Некорректные данные запроса (например, отсутствуют обязательные поля)")
    // POST /product
    @PostMapping
    public ResponseEntity<String> addProduct(
            @Parameter(description = "Данные для создания товара")
            @Valid @RequestBody ProductCreateRequest request
    ) {
        return ResponseEntity.ok("Товар добавлен id:" + productUseCase.add(request));
    }

    @Operation(summary = "Уменьшить количество товара на складе",
            description = "Уменьшает текущее количество товара на складе.")
    @ApiResponse(responseCode = "200", description = "Количество товара обновлено",
            content = @Content(schema = @Schema(implementation = String.class))) // Возвращает строку с новым количеством
    @ApiResponse(responseCode = "404", description = "Товар не найден")
    @ApiResponse(responseCode = "400", description = "Некорректное значение количества (например, отрицательное или больше доступного)")
    // PATCH /product/{id}/reduce_stock
    @PatchMapping("/{id}/reduce_stock")
    public ResponseEntity<String> reduceProduct(
            @Parameter(description = "ID товара", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @PathVariable UUID id,
            @Parameter(description = "Количество для уменьшения")
            @Valid @RequestBody Integer count
    ) {
        return ResponseEntity.ok("количество товара: " + productUseCase.decrease(id, count));
    }

    @Operation(summary = "Увеличить количество товара на складе",
            description = "Увеличивает текущее количество товара на складе.")
    @ApiResponse(responseCode = "200", description = "Количество товара обновлено",
            content = @Content(schema = @Schema(implementation = String.class))) // Возвращает строку с новым количеством
    @ApiResponse(responseCode = "404", description = "Товар не найден")
    @ApiResponse(responseCode = "400", description = "Некорректное значение количества (например, отрицательное или больше доступного)")
    // PATCH /product/{id}/append_stock
    @PatchMapping("/{id}/append_stock")
    public ResponseEntity<String> appendProduct(
            @Parameter(description = "ID товара", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @PathVariable UUID id,
            @Parameter(description = "Количество для увеличения")
            @Valid @RequestBody Integer count
    ) {
        return ResponseEntity.ok("количество товара: " + productUseCase.appendStock(id, count));
    }

    @Operation(summary = "Изменить цену товара на складе")
    @ApiResponse(responseCode = "200", description = "Цена товара обновлена",
            content = @Content(schema = @Schema(implementation = String.class))) // Возвращает строку с новым количеством
    @ApiResponse(responseCode = "404", description = "Товар не найден")
    @ApiResponse(responseCode = "400", description = "Некорректное значение количества (например, отрицательное или больше доступного)")
    // PATCH /product/{id}/update_price
    @PatchMapping("/{id}/update_price")
    public ResponseEntity<String> updatePriceProduct(
            @Parameter(description = "ID товара", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @PathVariable UUID id,
            @Parameter(description = "Новая цена товара")
            @Valid @RequestBody Integer price
    ) {
        return ResponseEntity.ok("количество товара: " + productUseCase.updatePrice(id, price));
    }



    @Operation(summary = "Получить товар по ID",
            description = "Возвращает информацию о товаре по его уникальному идентификатору.")
    @ApiResponse(responseCode = "200", description = "Товар найден",
            content = @Content(schema = @Schema(implementation = ProductResponse.class)))
    @ApiResponse(responseCode = "404", description = "Товар не найден")
    // GET /product/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProduct(
            @Parameter(description = "ID товара", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(productUseCase.get(id));
    }

    @Operation(summary = "Получить список всех товаров",
            description = "Возвращает список всех товаров.")
    @ApiResponse(responseCode = "200", description = "Список товаров",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class))))
    // GET /product
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productUseCase.getAll()); // Предполагаем, что getAll возвращает List<ProductResponse>
    }

    @Operation(summary = "Удалить товар",
            description = "Удаляет товар из системы по его ID.")
    @ApiResponse(responseCode = "200", description = "Товар удален")
    @ApiResponse(responseCode = "404", description = "Товар не найден")
    // DELETE /product/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @Parameter(description = "ID товара для удаления", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @PathVariable UUID id
    ) {
        productUseCase.delete(id);
        return ResponseEntity.ok("Товар удален");
    }
}