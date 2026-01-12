package com.evandersondev.ecommerce.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.evandersondev.ecommerce.controller.dto.ApiResponse;
import com.evandersondev.ecommerce.controller.dto.CreateOrderDto;
import com.evandersondev.ecommerce.controller.dto.OrderResponseDto;
import com.evandersondev.ecommerce.controller.dto.OrderSummaryDto;
import com.evandersondev.ecommerce.controller.dto.PaginationResponse;
import com.evandersondev.ecommerce.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Void> createOrder(@RequestBody CreateOrderDto dto) {
        var order = this.orderService.createOrder(dto);
        return ResponseEntity.created(URI.create("/orders/" + order.getOrderId())).build();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<OrderSummaryDto>> listOrders(
            @RequestParam(value = "page", defaultValue = " 0") Integer page,
            @RequestParam(value = "pageSize", defaultValue = " 10") Integer pageSize) {

        var response = this.orderService.findAll(page, pageSize);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        response.getContent(),
                        new PaginationResponse(
                                response.getNumber(),
                                response.getSize(),
                                response.getTotalPages(),
                                response.getTotalElements())));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDto> listOrders(@PathVariable("orderId") Long orderId) {

        var order = this.orderService.findById(orderId);

        return order.isPresent()
                ? ResponseEntity.ok(OrderResponseDto.fromEntity(order.get()))
                : ResponseEntity.notFound().build();
    }

}
