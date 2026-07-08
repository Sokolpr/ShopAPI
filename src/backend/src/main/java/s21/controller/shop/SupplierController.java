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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.request.SupplierCreateRequest;
import s21.usecase.SupplierUseCase;
import s21.dto.shop.response.SupplierResponse;

import java.util.UUID;
@RestController
@RequestMapping("/api/v1/supplier")
@RequiredArgsConstructor
@Tag(name = "Поставщики", description = "API для управления поставщиками")
@SecurityRequirement(name = "Bearer Authentication")
@SecurityRequirement(name = "JWT")

public class SupplierController {
    private final SupplierUseCase supplierUseCase;

    @Operation(summary = "Добавить поставщика", description = "Создает нового поставщика в системе.")
    @ApiResponse(responseCode = "200", description = "Поставщик успешно добавлен",
    content = @Content( schema = @Schema ( implementation =  String.class)))
    @PostMapping()
    public ResponseEntity<String> addSupplier(
            @Parameter(description = "Данные для создания поставщика")
           @Valid @RequestBody SupplierCreateRequest request
    ) {
        return ResponseEntity.ok("Поставщик добавлен id: " + supplierUseCase.add(request));
    }

    @Operation(summary = "Обновить адрес поставщика", description = "Частичное обновление адреса поставщика.")
    @ApiResponse(responseCode = "200", description = "Адрес успешно обновлен",
            content = @Content( schema = @Schema ( implementation =  String.class)) )
    @PatchMapping("/update_address")
    public ResponseEntity<String> updateSupplierAddress(
            @Parameter(description = "ID поставщика", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @RequestParam UUID id,
            @Parameter(description = "Новые данные адреса")
           @Valid @RequestBody AddressCreateRequest address
    ) {
        supplierUseCase.update(id, address);
        return ResponseEntity.ok("адрес обновлен");
    }

    @Operation(summary = "Получить поставщика",
            description = "Возвращает информацию о поставщике по его ID.")
    @ApiResponse(responseCode = "200", description = "Поставщик найден",
            content = @Content(schema = @Schema(implementation = SupplierResponse.class)))
    @ApiResponse(responseCode = "404", description = "Поставщик не найден")
    @GetMapping("/{id}")
    public ResponseEntity<SupplierResponse> getSupplier(
            @Parameter(description = "ID поставщика", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(supplierUseCase.get(id));
    }

    @Operation(summary = "Получить всех поставщиков", description = "Возвращает список всех зарегистрированных поставщиков.")
    @ApiResponse(responseCode = "200", description = "Список получен")
    @GetMapping("/all")
    public ResponseEntity<?> getAllSuppliers() {
        return ResponseEntity.ok(supplierUseCase.getAll());
    }

    @Operation(summary = "Удалить поставщика", description = "Удаляет поставщика из системы.")
    @ApiResponse(responseCode = "200", description = "Поставщик удален")
    @ApiResponse(responseCode = "404", description = "Поставщик не найден")
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteSupplier(
            @Parameter(description = "ID поставщика для удаления")
            @RequestParam UUID id
    ) {
        supplierUseCase.delete(id);
        return ResponseEntity.ok("Поставщик удален");
    }
}