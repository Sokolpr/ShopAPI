package s21.di;


import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import s21.service.auth.AuthFilter;

import javax.sql.DataSource;
import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class AuthConfiguration {



    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthFilter authFilter)
            throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize-> authorize.
                        requestMatchers("**").permitAll().
                        requestMatchers("/api/v1/register","/api/v1/reset","/api/v1/auth").permitAll().requestMatchers(
                                // Swagger UI - основные пути
                                "/swagger-ui/**",                           // Стандартный Swagger UI
                                "/swagger-ui.html",                         // Стандартный Swagger UI
                                "/api/v1/swagger/**",                       // Ваш кастомный Swagger
                                "/api/v1/swagger-ui/**",                    // Ваш кастомный Swagger (альтернатива)
                                "/api/v1/swagger/swagger-ui/index.html",   // Ваш конкретный путь
                                "/api/v1/swagger/index.html",              // Ваш конкретный путь (редирект)

                                // API Docs
                                "/api/backend/v3/api-docs/**",              // Ваши API docs
                                "/v3/api-docs/**",                         // Стандартные API docs
                                "/v3/api-docs.yaml",                       // YAML формат

                                // Webjars (необходимы для Swagger UI)
                                "/webjars/**",                             // Визуальные компоненты Swagger

                                // Swagger Resources (необходимы для Swagger UI)
                                "/swagger-resources/**",
                                "/swagger-resources"
                        ).permitAll()

                        .anyRequest().authenticated())
                .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class)
                .sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();
    }



}
