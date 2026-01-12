package com.evandersondev.ecommerce.controller.dto;

public record OrderItemDto(
        Integer quantity,
        Long productId) {
}
