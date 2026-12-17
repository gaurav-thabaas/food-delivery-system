package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.OrderRequestDto;
import com.gaurav.food_delivery_system.dto.responce.OrderResponceDto;
import com.gaurav.food_delivery_system.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    // ================= CREATE ORDER =================

    @PostMapping("/user/{userId}")
    public ResponseEntity<OrderResponceDto> createOrder(
            @PathVariable Long userId,
            @Valid @RequestBody OrderRequestDto request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderService.createOrder(userId, request));
    }


    // ================= GET BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponceDto> getOrderById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderService.getOrderById(id)
        );
    }


    // ================= GET USER ORDERS =================

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponceDto>> getUserOrders(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                orderService.getUserOrders(userId)
        );
    }


    // ================= GET RESTAURANT ORDERS =================

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<OrderResponceDto>> getRestaurantOrders(
            @PathVariable Long restaurantId) {

        return ResponseEntity.ok(
                orderService.getRestaurantOrders(restaurantId)
        );
    }


    // ================= UPDATE =================

    @PutMapping("/{id}")
    public ResponseEntity<OrderResponceDto> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequestDto request) {

        return ResponseEntity.ok(
                orderService.updateOrder(id, request)
        );
    }


    // ================= DELETE =================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(
            @PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }
}