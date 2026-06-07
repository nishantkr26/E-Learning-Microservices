package com.nishant.microservices.order.dto;
import java.math.BigDecimal;

public record OrderRequest(Long id, String orderNumber, String skuCode, Integer quantity, BigDecimal price, UserDetails userDetails) {
    public record UserDetails(String firstName,String lastName, String email) {
    }
}