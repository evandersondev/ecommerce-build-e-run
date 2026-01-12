package com.evandersondev.ecommerce.controller.dto;

import java.util.List;

import com.evandersondev.ecommerce.entities.ProductEntity;
import com.evandersondev.ecommerce.entities.TagEntity;

public record ProductResponseDto(
                Long productId,
                String productName,
                List<TagResponseDto> tags) {

        public static ProductResponseDto fromEntity(ProductEntity product) {
                return new ProductResponseDto(
                                product.getProductId(),
                                product.getProductName(),
                                getTags(product.getTags()));
        }

        private static List<TagResponseDto> getTags(List<TagEntity> tags2) {
                return tags2.stream().map(TagResponseDto::fromEntity).toList();
        }
}
