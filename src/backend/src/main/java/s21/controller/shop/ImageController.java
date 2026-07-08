package s21.controller.shop;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import s21.usecase.ImageUseCase;

import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/image")
@RequiredArgsConstructor
@Tag(name = "Изображения", description = "API для управления изображениями товаров")
@SecurityRequirement(name = "Bearer Authentication")
@SecurityRequirement(name = "JWT")
public class ImageController {
    private final ImageUseCase imageUseCase;

    @Operation(summary = "Добавить изображение",
            description = "Загружает файл изображения для конкретного продукта",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody( // Описание RequestBody для POST/PUT
                    content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE // Указываем тип контента
                    )
            )
    )
    @ApiResponse(responseCode = "200", description = "Изображение успешно добавлено",
            content = @Content(schema = @Schema(implementation = String.class))) // Возвращает ID изображения
    @ApiResponse(responseCode = "400", description = "Некорректные данные запроса (например, нет файла или ID продукта)")
    @ApiResponse(responseCode = "404", description = "Продукт не найден")
    @PostMapping()
    public ResponseEntity<String> addImage(
            @Parameter(description = "ID продукта", example = "a1b2c3d4-e5f6-7890-1234-567890abcdef")
            @RequestParam UUID idProduct,
            @Parameter(description = "Файл изображения")
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        return ResponseEntity.ok("Изображение добавлено, id: " + imageUseCase.add(file, idProduct));
    }

    @Operation(summary = "Обновить изображение",
            description = "Заменяет существующее изображение новым файлом",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE
                    )
            )
    )
    @ApiResponse(responseCode = "200", description = "Изображение успешно обновлено")
    @ApiResponse(responseCode = "400", description = "Некорректные данные запроса (нет файла или ID изображения)")
    @ApiResponse(responseCode = "404", description = "Изображение или продукт не найдены")
    @PutMapping(value = "/update")
    public ResponseEntity<String> updateImage(
            @Parameter(description = "ID изображения для обновления", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @RequestParam UUID id,
            @Parameter(description = "Новый файл изображения")
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        imageUseCase.update(id, file);
        return ResponseEntity.ok("Изображение обновлено");
    }

    @Operation(summary = "Удалить изображение", description = "Удаляет запись и сам файл изображения")
    @ApiResponse(responseCode = "200", description = "Изображение удалено")
    @ApiResponse(responseCode = "404", description = "Изображение не найдено")
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteImage(
            @Parameter(description = "ID изображения для удаления", example = "f1e2d3c4-b5a6-7890-1234-567890abcdef")
            @RequestParam UUID id
    ) {
        imageUseCase.delete(id);
        return ResponseEntity.ok("Изображение удалено");
    }

    @Operation(summary = "Получить изображение по ID", description = "Возвращает данные изображения (например, в виде потока байт)")
    @ApiResponse(responseCode = "200", description = "Изображение найдено",
            content = @Content(mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE, // Примерный тип контента
                    schema = @Schema(type = "string", format = "binary") // Указываем, что это бинарные данные
            ))
    @ApiResponse(responseCode = "404", description = "Изображение не найдено")
    @GetMapping("/{id}")
    public ResponseEntity<?> getImageByID(@PathVariable UUID id) {
        // Здесь предполагается, что imageUseCase.get(id) возвращает что-то вроде Resource<InputStream>
        // Или вы можете возвращать ResponseEntity<byte[]>
        return ResponseEntity.ok(imageUseCase.get(id));
    }

    @Operation(summary = "Получить изображения продукта", description = "Возвращает список изображений, привязанных к продукту")
    @ApiResponse(responseCode = "404", description = "Продукт не найден")
    @GetMapping("/get")
    public ResponseEntity<?> getImageByProductID(@RequestParam UUID idProduct) {
        return ResponseEntity.ok(imageUseCase.getByProductId(idProduct));
    }
}