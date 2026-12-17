package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.OrderItemRequestDto;
import com.gaurav.food_delivery_system.dto.responce.OrderItemResponceDto;
import com.gaurav.food_delivery_system.service.OrderItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }


    // ================= CREATE =================

    @PostMapping("/order/{orderId}/menu-item/{menuItemId}")
    public ResponseEntity<OrderItemResponceDto> createOrderItem(
            @PathVariable Long orderId,
            @PathVariable Long menuItemId,
            @Valid @RequestBody OrderItemRequestDto request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderItemService.createOrderItem(
                        orderId,
                        menuItemId,
                        request
                ));
    }


    // ================= GET BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<OrderItemResponceDto> getOrderItemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderItemService.getOrderItemById(id)
        );
    }


    // ================= GET ORDER ITEMS =================

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItemResponceDto>> getOrderItems(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                orderItemService.getOrderItems(orderId)
        );
    }


    // ================= UPDATE =================

    @PutMapping("/{id}")
    public ResponseEntity<OrderItemResponceDto> updateOrderItem(
            @PathVariable Long id,
            @Valid @RequestBody OrderItemRequestDto request) {

        return ResponseEntity.ok(
                orderItemService.updateOrderItem(id, request)
        );
    }


    // ================= DELETE =================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrderItem(
            @PathVariable Long id) {

        orderItemService.deleteOrderItem(id);

        return ResponseEntity.noContent().build();
    }
}