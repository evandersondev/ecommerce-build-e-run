package com.evandersondev.ecommerce.service;

import org.springframework.stereotype.Service;

import com.evandersondev.ecommerce.entities.OrderEntity;
import com.evandersondev.ecommerce.repository.OrderItemRepository;
import com.evandersondev.ecommerce.repository.OrderRepository;
import com.evandersondev.ecommerce.repository.ProductRepository;
import com.evandersondev.ecommerce.repository.UserRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
            UserRepository userRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    public OrderEntity createOrder() {
        return null;
    }

}
