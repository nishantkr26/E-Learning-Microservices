package com.nishant.microservices.inventory.config;

import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.ExternalDocumentation;
import org.springframework.context.annotation.Bean;

@Configuration
public class OpenAPIConfig {
    // This class can be used to customize the OpenAPI documentation if needed.
    // For example, you can add API info, servers, etc.
    @Bean
    public OpenAPI inventoryServiceAPI() {
        return new OpenAPI()
                .info(new Info().title("Inventory Service API")
                    .description("API documentation for the Inventory Service")
                    .version("1.0.0").license(new License().name("Apache 2.0")))
                .externalDocs(new ExternalDocumentation()
                    .description("Inventory Service Wiki Documentation")
                    .url("https://example.com/inventory-service-docs"));
        // Custom configuration can be added here if necessary.
    }
} 