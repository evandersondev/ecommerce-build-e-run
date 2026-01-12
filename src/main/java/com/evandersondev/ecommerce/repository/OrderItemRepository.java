package com.evandersondev.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evandersondev.ecommerce.entities.OrderItemEntity;
import com.evandersondev.ecommerce.entities.OrderItemId;

public interface OrderItemRepository extends JpaRepository<OrderItemEntity, OrderItemId> {
}
