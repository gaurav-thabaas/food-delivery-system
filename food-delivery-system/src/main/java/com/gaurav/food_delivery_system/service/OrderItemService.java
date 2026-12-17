package com.gaurav.food_delivery_system.service;


import com.gaurav.food_delivery_system.dto.request.OrderItemRequestDto;
import com.gaurav.food_delivery_system.dto.responce.OrderItemResponceDto;
import com.gaurav.food_delivery_system.entity.MenuItem;
import com.gaurav.food_delivery_system.entity.Order;
import com.gaurav.food_delivery_system.entity.OrderItem;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.MenuItemRepository;
import com.gaurav.food_delivery_system.repository.OrderItemRepository;
import com.gaurav.food_delivery_system.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository,
                            OrderRepository orderRepository,
                            MenuItemRepository menuItemRepository) {
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
        this.menuItemRepository = menuItemRepository;
    }

    // ================= CREATE ORDER ITEM =================

    @Transactional
    public OrderItemResponceDto createOrderItem(
            Long orderId,
            Long menuItemId,
            OrderItemRequestDto request) {

        Order order = orderRepository
                .findByIdAndIsDeletedFalse(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        MenuItem menuItem = menuItemRepository
                .findByIdAndIsDeletedFalse(menuItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));

        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than 0"
            );
        }

        if (request.getPrice() == null || request.getPrice() <= 0) {
            throw new IllegalArgumentException(
                    "Price must be greater than 0"
            );
        }

        OrderItem orderItem = new OrderItem();

        orderItem.setQuantity(request.getQuantity());
        orderItem.setPrice(request.getPrice());
        orderItem.setOrder(order);
        orderItem.setMenuItem(menuItem);

        OrderItem savedItem = orderItemRepository.save(orderItem);

        return mapToResponse(savedItem);
    }


    // ================= GET BY ID =================

    public OrderItemResponceDto getOrderItemById(Long id) {

        OrderItem orderItem = orderItemRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order item not found"));

        return mapToResponse(orderItem);
    }


    // ================= GET ORDER ITEMS =================

    public List<OrderItemResponceDto> getOrderItems(Long orderId) {

        orderRepository
                .findByIdAndIsDeletedFalse(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        return orderItemRepository
                .findByOrderIdAndIsDeletedFalse(orderId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // ================= UPDATE =================

    @Transactional
    public OrderItemResponceDto updateOrderItem(
            Long id,
            OrderItemRequestDto request) {

        OrderItem orderItem = orderItemRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order item not found"));

        if (request.getQuantity() != null) {

            if (request.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Quantity must be greater than 0"
                );
            }

            orderItem.setQuantity(request.getQuantity());
        }

        if (request.getPrice() != null) {

            if (request.getPrice() <= 0) {
                throw new IllegalArgumentException(
                        "Price must be greater than 0"
                );
            }

            orderItem.setPrice(request.getPrice());
        }

        OrderItem updatedItem = orderItemRepository.save(orderItem);

        return mapToResponse(updatedItem);
    }


    // ================= DELETE =================

    @Transactional
    public void deleteOrderItem(Long id) {

        OrderItem orderItem = orderItemRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order item not found"));

        orderItem.setIsDeleted(true);

        orderItemRepository.save(orderItem);
    }


    // ================= MAPPER =================

    private OrderItemResponceDto mapToResponse(OrderItem orderItem) {

        OrderItemResponceDto response = new OrderItemResponceDto();

        response.setId(orderItem.getId());
        response.setQuantity(orderItem.getQuantity());
        response.setPrice(orderItem.getPrice());

        int amount = orderItem.getQuantity() * orderItem.getPrice();

        response.setAmount(amount);

        return response;
    }
}