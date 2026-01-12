package com.evandersondev.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evandersondev.ecommerce.entities.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
}
