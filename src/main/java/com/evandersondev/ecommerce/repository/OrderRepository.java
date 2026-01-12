package com.evandersondev.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evandersondev.ecommerce.entities.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
