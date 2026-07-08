package s21.controller.shop;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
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
import s21.dto.shop.request.AddressCreateRequest;
import s21.dto.shop.request.ClientCreateRequest;
import s21.usecase.ClientUseCase;
import s21.dto.shop.response.ClientResponse;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/client")
@RequiredArgsConstructor
@Tag(name = "Клиенты", description = "API для управления клиентами")
@SecurityRequirement(name = "Bearer Authentication")
@SecurityRequirement(name = "JWT")
public class ClientController {

    private final ClientUseCase clientUseCase;

    @Operation(summary = "Добавить клиента", description = "Создает нового клиента в системе")
    @ApiResponse(responseCode = "200", description = "Клиент успешно добавлен")
    @PostMapping()
    public ResponseEntity<String> addClient(
            @Parameter(description = "Данные для создания клиента")
            @Valid @RequestBody ClientCreateRequest request
    ) {
        UUID idClient = clientUseCase.add(request);
        return ResponseEntity.ok("Клиент добавлен, id:" + idClient);
    }

    @Operation(summary = "Удалить клиента", description = "Удаляет клиента, передавая ID через заголовок X-Client-Id")
    @ApiResponse(responseCode = "200", description = "Клиент удален")
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteClient(
            @Parameter(description = "ID клиента в заголовке", required = true, in = ParameterIn.HEADER, example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
            @RequestHeader("X-Client-Id") UUID id
    ) {
        clientUseCase.delete(id);
        return ResponseEntity.ok("Клиент удален");
    }

    @Operation(summary = "Обновить адрес клиента", description = "Частичное обновление адреса существующего клиента")
    @ApiResponse(responseCode = "200", description = "Адрес обновлен")
    @PatchMapping("/update_address")
    public ResponseEntity<String> updateClientAddress(
            @Parameter(description = "ID клиента", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
            @RequestParam UUID id,
            @Parameter(description = "Новые данные адреса")
            @Valid @RequestBody AddressCreateRequest address
    ) {
        clientUseCase.updateClientAddress(id, address);
        return ResponseEntity.ok("Адрес обновлен");
    }

    @Operation(summary = "Найти клиента по ФИО", description = "Поиск клиента по имени и фамилии")
    @ApiResponse(responseCode = "200", description = "Клиент найден",
            content = @Content(schema = @Schema(implementation = ClientResponse.class)))
    @GetMapping
    public ResponseEntity<ClientResponse> getClient(
            @Parameter(description = "Имя клиента", example = "Иван")
            @RequestParam String name,
            @Parameter(description = "Фамилия клиента", example = "Петров")
            @RequestParam String surname
    ) {
        return ResponseEntity.ok(clientUseCase.getByFIO(name, surname));
    }

    @Operation(summary = "Получить всех клиентов",
            description = "Возвращает список всех клиентов с пагинацией.")
    @ApiResponse(responseCode = "200", description = "Список получен",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ClientResponse.class))))
    @GetMapping("/all")
    public ResponseEntity<List<ClientResponse>> getAllClients(
            @Parameter(description = "Лимит записей", example = "10")
            @RequestParam(defaultValue = "10") Integer limit,
            @Parameter(description = "Смещение (offset)", example = "0")
            @RequestParam(defaultValue = "0") Integer offset
    ) {
        return ResponseEntity.ok(clientUseCase.getAll(limit, offset));
    }
}