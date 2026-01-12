package com.evandersondev.ecommerce.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.evandersondev.ecommerce.controller.dto.CreateOrderDto;
import com.evandersondev.ecommerce.controller.dto.OrderItemDto;
import com.evandersondev.ecommerce.controller.dto.OrderSummaryDto;
import com.evandersondev.ecommerce.entities.OrderEntity;
import com.evandersondev.ecommerce.entities.OrderItemEntity;
import com.evandersondev.ecommerce.entities.OrderItemId;
import com.evandersondev.ecommerce.entities.ProductEntity;
import com.evandersondev.ecommerce.entities.UserEntity;
import com.evandersondev.ecommerce.exception.CreateOrderException;
import com.evandersondev.ecommerce.repository.OrderRepository;
import com.evandersondev.ecommerce.repository.ProductRepository;
import com.evandersondev.ecommerce.repository.UserRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
            UserRepository userRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    public OrderEntity createOrder(CreateOrderDto dto) {
        var order = new OrderEntity();

        var user = this.validateUser(dto);
        var orderItems = this.validateOrderItems(order, dto);
        var total = calculateOrderTotal(orderItems);

        order.setOrderDate(LocalDateTime.now());
        order.setTotal(total);
        order.setUser(user);
        order.setItems(orderItems);

        return this.orderRepository.save(order);
    }

    private UserEntity validateUser(CreateOrderDto dto) {
        return this.userRepository.findById(dto.userId())
                .orElseThrow(() -> new CreateOrderException("User not found"));
    }

    private List<OrderItemEntity> validateOrderItems(OrderEntity order, CreateOrderDto dto) {
        if (dto.items().isEmpty()) {
            throw new CreateOrderException("Order items is empty");
        }

        return dto.items().stream().map(item -> getOrderItemEntity(order, item)).toList();
    }

    private OrderItemEntity getOrderItemEntity(OrderEntity order, OrderItemDto orderItem) {
        var orderItemEntity = new OrderItemEntity();
        var id = new OrderItemId();
        var product = getProduct(orderItem.productId());

        id.setProduct(product);
        id.setOrder(order);

        orderItemEntity.setId(id);
        orderItemEntity.setQuantity(orderItem.quantity());
        orderItemEntity.setSalePrice(product.getPrice());

        return orderItemEntity;
    }

    private ProductEntity getProduct(Long productId) {
        return this.productRepository.findById(productId)
                .orElseThrow(() -> new CreateOrderException("Product not found"));
    }

    private BigDecimal calculateOrderTotal(List<OrderItemEntity> items) {
        return items.stream()
                .map(i -> i.getSalePrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
    }

    public Page<OrderSummaryDto> findAll(Integer page, Integer pageSize) {
        return this.orderRepository.findAll(PageRequest.of(page, pageSize))
                .map(entity -> {
                    return new OrderSummaryDto(
                            entity.getOrderId(),
                            entity.getOrderDate(),
                            entity.getUser().getUserId(),
                            entity.getTotal());
                });
    }

    public Optional<OrderEntity> findById(Long orderId) {
        return this.orderRepository.findById(orderId);
    }

}
