package com.demo.security.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.security.*;
import org.springframework.context.annotation.*;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Spring Security with JWT API")
                .version("1.0.0")
                .description("Secure REST APIs using Spring Security and JWT. " +
                    "GET /api/products/** is public. POST, PUT, DELETE require a Bearer token."))
            .components(new Components()
                .addSecuritySchemes("bearerAuth",
                    new SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")
                        .description("Enter your JWT token")))
            .security(List.of(new SecurityRequirement().addList("bearerAuth")));
    }
}
