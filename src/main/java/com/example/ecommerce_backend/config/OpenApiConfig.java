package com.example.ecommerce_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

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
                                .url("https://yusufozcan.space")));
    }
}