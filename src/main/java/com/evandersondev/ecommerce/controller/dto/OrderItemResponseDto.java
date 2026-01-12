package com.evandersondev.ecommerce.controller.dto;

import java.math.BigDecimal;

import com.evandersondev.ecommerce.entities.OrderItemEntity;

public record OrderItemResponseDto(
        BigDecimal salePrice,
        Integer quantity,
        ProductResponseDto product) {
    public static OrderItemResponseDto fromEntity(OrderItemEntity entity) {
        return new OrderItemResponseDto(
                entity.getSalePrice(),
                entity.getQuantity(),
                ProductResponseDto.fromEntity(entity.getId().getProduct()));
    }
}
