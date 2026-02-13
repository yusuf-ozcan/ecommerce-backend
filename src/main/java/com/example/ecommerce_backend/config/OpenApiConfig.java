package com.example.ecommerce_backend.config;

import java.math.BigDecimal;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Schema;

/**
 * Configuration class to set up OpenAPI/Swagger documentation.
 * Resolves 500 Internal Server Error related to BigDecimal mapping.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Ecommerce Backend API")
                        .version("1.0.0")
                        .description("REST API documentation for the Spring Boot E-commerce project.")
                        .contact(new Contact()
                                .name("Yusuf Özcan")
                                .url("https://yusufozcan.space")))
                .components(new Components()
                        // BigDecimal tipinin Swagger şemasında 'number' olarak görünmesini sağlar
                        .addSchemas("BigDecimal", new Schema<BigDecimal>()
                                .type("number")
                                .format("decimal")));
    }
}