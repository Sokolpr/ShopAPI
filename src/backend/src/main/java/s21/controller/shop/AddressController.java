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
import s21.usecase.AddressUseCase;
import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.response.AddressResponse;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
@Tag(name = "Адреса", description = "API для управления почтовыми адресами")
@SecurityRequirement(name = "Bearer Authentication")
@SecurityRequirement(name = "JWT")
public class AddressController {
    private final AddressUseCase addressUseCase;

    @Operation(summary = "Добавить адрес", description = "Создает новый адрес в системе и возвращает его ID")
    @ApiResponse(responseCode = "200", description = "Адрес успешно создан",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(responseCode = "409", description = "Адрес уже существует")

    @PostMapping()
    public ResponseEntity<String> addAddress(
            @Parameter(description = "Данные для создания адреса")
            @Valid @RequestBody AddressCreateRequest request
    ) {
        UUID id = addressUseCase.add(request);
        return ResponseEntity.ok("Добавлен адрес " + id);
    }

    @Operation(summary = "Получить адрес", description = "Возвращает информацию об адресе по его уникальному ID")
    @ApiResponse(responseCode = "200", description = "Адрес найден",
            content = @Content(schema = @Schema(implementation = AddressResponse.class))) // Указываем класс ответа
    @ApiResponse(responseCode = "404", description = "Адрес не найден")
    @GetMapping("/{id}")
    public ResponseEntity<AddressResponse> getAddress(
            @Parameter(description = "ID адреса", example = "550e8400-e29b-41d4-a716-446655440000")
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(addressUseCase.getById(id));
    }

    @Operation(summary = "Удалить адрес", description = "Удаляет адрес из базы данных")
    @ApiResponse(responseCode = "200", description = "Адрес успешно удален")
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteAddress(
            @Parameter(description = "ID удаляемого адреса", example = "550e8400-e29b-41d4-a716-446655440000")
            @RequestParam UUID id
    ) {
        addressUseCase.delete(id);
        return ResponseEntity.ok("Адрес удален");
    }

    @Operation(summary = "Обновить адрес", description = "Изменяет данные существующего адреса")
    @ApiResponse(responseCode = "200", description = "Адрес успешно обновлен")
    @ApiResponse(responseCode = "404", description = "Адрес не найден")
    @PutMapping("/update")
    public ResponseEntity<String> updateAddress(
            @Parameter(description = "ID адреса для обновления", example = "550e8400-e29b-41d4-a716-446655440000")
            @RequestParam UUID id,
            @Parameter(description = "Новые данные адреса")
            @Valid @RequestBody AddressCreateRequest request // Добавили @Valid
    ) {
        addressUseCase.update(id, request);
        return ResponseEntity.ok("Адрес обновлен");
    }
}