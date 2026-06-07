package com.nishant.microservices.product_service.config;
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
    public OpenAPI productServiceAPI() {
        return new OpenAPI()
                .info(new Info().title("Product Service API")
                    .description("API documentation for the Product Service")
                    .version("1.0.0").license(new License().name("Apache 2.0")))
                .externalDocs(new ExternalDocumentation()
                    .description("Product Service Wiki Documentation")
                    .url("https://example.com/product-service-docs"));
        // Custom configuration can be added here if necessary.
    }
}