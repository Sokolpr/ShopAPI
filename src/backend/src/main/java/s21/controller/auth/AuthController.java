package s21.controller.auth;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import s21.dto.auth.*;
import s21.grpc.common.JwtResponseGrpc;
import s21.service.auth.AuthGrpcClient;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1")

@Tag(name = "Сервис авторизации")
public class AuthController {
    private final AuthGrpcClient authService;

    @Operation(summary = "Зарегистрироваться", description = "Создать нового пользователя в системе")
    @ApiResponse(responseCode = "200", description = "Пользователь зарегистрирован",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(responseCode = "409", description = "Пользователь с таким логином уже существует")
    @PostMapping("/register")
    public ResponseEntity<String> signup(
            @Parameter(description = "Данные для создателя пользователя")
            @RequestBody SignupRequest request) {
        authService.signup(request);
        return ResponseEntity.ok("Пользователь зарегистрирован");
    }

    ;

    @PostMapping("/auth")
    @Operation(summary = "Авторизация", description = "Авторизоваться в системе")
    @ApiResponse(responseCode = "200", description = "Авторизация прошла успешно",
            content = @Content(schema = @Schema(implementation = JwtResponse.class)))
    @ApiResponse(responseCode = "401", description = "Неверный логин или пароль")
    public ResponseEntity<JwtResponse> auth(
            @Parameter(description = "Данные для авторизации")
            @Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.auth(request));

    }

    ;

    @PostMapping("/reset")
    @Operation(summary = "Восстановление пароля")
    @ApiResponse(responseCode = "200", description = "Временный пароль отправлен на почту",
            content = @Content(schema = @Schema(implementation = JwtResponse.class)))
    @ApiResponse(responseCode = "404", description = "Такого логина не существует")
    public ResponseEntity<String> reset(
            @Parameter(description = "Запрос на восстановление пароля")
            @Valid @RequestBody ResetPasswordRequest request) {

        return ResponseEntity.ok(authService.resetPassword(request));
    }

    ;

    @PostMapping("/change")
    @Operation(summary = "Изменение пароля")
    @ApiResponse(responseCode = "200", description = "Пароль изменен",
            content = @Content(schema = @Schema(implementation = JwtResponse.class)))
    @ApiResponse(responseCode = "401", description = "Неверный логин или пароль")
    @SecurityRequirement(name = "Bearer Authentication")
    @SecurityRequirement(name = "JWT")

    public ResponseEntity<String> change(@RequestBody ChangePasswordRequest request) {
        authService.changePassword(request);
        return ResponseEntity.ok("Пароль изменен");
    }



    @PostMapping("/updateAccessToken")
    public ResponseEntity<JwtResponseGrpc> updateAccessToken(@RequestParam String refreshToken) {

        return ResponseEntity.ok(authService.updateAccessToken(refreshToken));

    }

    @PostMapping("/updateRefreshToken")
    public ResponseEntity<JwtResponseGrpc> updateRefreshToken(@RequestParam String refreshToken) {
        return ResponseEntity.ok(authService.updateRefreshToken(refreshToken));
    }
}
