package com.nishant.microservices.api_gateway.routes;

import org.springframework.cloud.gateway.server.mvc.filter.CircuitBreakerFilterFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;
import java.net.URI;

// IMPORTANT: These are the WebMVC specific gateway imports
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.web.servlet.function.RequestPredicates.path;
import static org.springframework.cloud.gateway.server.mvc.filter.FilterFunctions.setPath;
import org.springframework.http.HttpStatus;

@Configuration
public class Routes {

    @Bean
    public RouterFunction<ServerResponse> productServiceRoute() {
        return route("product-service")
                .route(path("/api/products"), http(URI.create("http://localhost:8080")))
                .filter(CircuitBreakerFilterFunctions.circuitBreaker("productServiceCircuitBreaker",
                    URI.create("forward:/fallbackRoute")))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> orderServiceRoute() {
        return route("order-service")
                .route(path("/api/order"), http(URI.create("http://localhost:8081")))
                .filter(CircuitBreakerFilterFunctions.circuitBreaker("orderServiceCircuitBreaker",
                    URI.create("forward:/fallbackRoute")))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> inventoryServiceRoute() {
        return route("inventory-service")
                .route(path("/api/inventory"), http(URI.create("http://localhost:8082")))
                .filter(CircuitBreakerFilterFunctions.circuitBreaker("inventoryServiceCircuitBreaker",
                    URI.create("forward:/fallbackRoute")))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> productServiceSwaggerRoute(){
        return route("product-service-swagger")
                .route(path("/aggregate/product-service/v3/api-docs"), http(URI.create("http://localhost:8080"))).filter(CircuitBreakerFilterFunctions.circuitBreaker("productServiceSwaggerCircuitBreaker",
                    URI.create("forward:/fallbackRoute")))
                .filter(setPath("/api-docs"))
                .build(); 
    }

    @Bean
    public RouterFunction<ServerResponse> orderServiceSwaggerRoute(){
        return route("order-service-swagger")
                .route(path("/aggregate/order-service/v3/api-docs"), http(URI.create("http://localhost:8081"))).filter(CircuitBreakerFilterFunctions.circuitBreaker("orderServiceSwaggerCircuitBreaker",
                    URI.create("forward:/fallbackRoute")))
                .filter(setPath("/api-docs"))
                .build(); 
    }

    @Bean
    public RouterFunction<ServerResponse> inventoryServiceSwaggerRoute(){
        return route("inventory-service-swagger")
                .route(path("/aggregate/inventory-service/v3/api-docs"), http(URI.create("http://localhost:8082"))).filter(CircuitBreakerFilterFunctions.circuitBreaker("inventoryServiceSwaggerCircuitBreaker",
                    URI.create("forward:/fallbackRoute")))
                .filter(setPath("/api-docs"))
                .build(); 
    }

    @Bean
    public RouterFunction<ServerResponse> fallbackRoute(){
        return route("fallbackroute")
        .GET("/fallbackRoute",request-> ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE).body("Service is currently unavailable. Please try again later."))
        .build();
    }
}