package com.cineverse.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Programmatic Swagger / OpenAPI configuration.
 * The UI is auto-registered by springdoc at:  http://localhost:8080/swagger-ui.html
 * The raw JSON spec is available at:           http://localhost:8080/v3/api-docs
 */
@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI cineVerseOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("CineVerse API")
                        .description("Movie Management REST API built with Spring Boot. "
                                + "Provides full CRUD plus filtering, pagination and sorting endpoints.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("CineVerse Team")
                                .email("team@cineverse.com")
                                .url("https://cineverse.com"))
                        .license(new License().name("MIT").url("https://opensource.org/licenses/MIT")));
    }
}
