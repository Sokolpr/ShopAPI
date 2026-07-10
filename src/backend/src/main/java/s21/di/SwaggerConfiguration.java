package s21.di;
package s21.di;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        // 1. Создаем схему безопасности (JWT)
        SecurityScheme securityScheme = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .description("Введите JWT токен: Bearer <токен>")
                .name("Authorization")
                .in(SecurityScheme.In.HEADER);

        // 2. Создаем требование безопасности
        SecurityRequirement securityRequirement = new SecurityRequirement()
                .addList("JWT");

        return new OpenAPI()
                .info(new Info()
                        .title("ShopAPI")
                        .version("1.0")
                        .description("API для управления магазином")
                )
                .servers(List.of(
                        new Server().url("https://localhost").description("Backend API")
                ))
                // 3. Регистрируем схему в компонентах
                .components(new Components()
                        .addSecuritySchemes("JWT", securityScheme)
                )
                // 4. Добавляем глобальное требование безопасности
                .addSecurityItem(securityRequirement);
    }
}