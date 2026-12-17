package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.OrderRequestDto;
import com.gaurav.food_delivery_system.dto.responce.OrderResponceDto;
import com.gaurav.food_delivery_system.entity.Address;
import com.gaurav.food_delivery_system.entity.Cart;
import com.gaurav.food_delivery_system.entity.CartItem;
import com.gaurav.food_delivery_system.entity.MenuItem;
import com.gaurav.food_delivery_system.entity.Order;
import com.gaurav.food_delivery_system.entity.OrderItem;
import com.gaurav.food_delivery_system.entity.User;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.AddressRepository;
import com.gaurav.food_delivery_system.repository.CartRepository;
import com.gaurav.food_delivery_system.repository.OrderRepository;
import com.gaurav.food_delivery_system.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final CartRepository cartRepository;

    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository,
                        AddressRepository addressRepository,
                        CartRepository cartRepository) {

        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.cartRepository = cartRepository;
    }


    // ================= CREATE ORDER =================

    @Transactional
    public OrderResponceDto createOrder(
            Long userId,
            OrderRequestDto request) {

        User user = userRepository
                .findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Address address = addressRepository
                .findByIdAndIsDeletedFalse(request.getAddressId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Address not found"));

        Cart cart = cartRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart not found"));

        List<CartItem> cartItems = cart.getCartItems()
                .stream()
                .filter(item ->
                        !Boolean.TRUE.equals(item.getIsDeleted()))
                .toList();

        if (cartItems.isEmpty()) {
            throw new IllegalArgumentException(
                    "Cart is empty"
            );
        }

        CartItem firstCartItem = cartItems.get(0);

        MenuItem firstMenuItem = firstCartItem.getMenuItem();

        Order order = new Order();

        order.setTotalAmount(cart.getTotalAmount());
        order.setOrderTime(LocalDateTime.now());
        order.setPaymentMethod(request.getPaymentMethod());
        order.setUser(user);
        order.setAddress(address);
        order.setRestaurant(firstMenuItem.getRestaurant());

        for (CartItem cartItem : cartItems) {

            OrderItem orderItem = new OrderItem();

            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getPrice().intValue());
            orderItem.setMenuItem(cartItem.getMenuItem());
            orderItem.setOrder(order);

            order.getOrderItems().add(orderItem);
        }

        Order savedOrder = orderRepository.save(order);

        cartItems.forEach(item -> {
            item.setIsDeleted(true);
        });

        cart.setTotalAmount(0);
        cartRepository.save(cart);

        return mapToResponse(savedOrder);
    }


    // ================= GET BY ID =================

    public OrderResponceDto getOrderById(Long id) {

        Order order = orderRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        return mapToResponse(order);
    }


    // ================= GET USER ORDERS =================

    public List<OrderResponceDto> getUserOrders(Long userId) {

        userRepository
                .findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return orderRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // ================= GET RESTAURANT ORDERS =================

    public List<OrderResponceDto> getRestaurantOrders(
            Long restaurantId) {

        return orderRepository
                .findByRestaurantIdAndIsDeletedFalse(restaurantId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // ================= UPDATE ORDER =================

    @Transactional
    public OrderResponceDto updateOrder(
            Long id,
            OrderRequestDto request) {

        Order order = orderRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        if (request.getAddressId() != null) {

            Address address = addressRepository
                    .findByIdAndIsDeletedFalse(request.getAddressId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Address not found"));

            order.setAddress(address);
        }

        if (request.getPaymentMethod() != null) {
            order.setPaymentMethod(request.getPaymentMethod());
        }

        Order updatedOrder = orderRepository.save(order);

        return mapToResponse(updatedOrder);
    }


    // ================= DELETE ORDER =================

    @Transactional
    public void deleteOrder(Long id) {

        Order order = orderRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        order.setIsDeleted(true);

        orderRepository.save(order);
    }


    // ================= MAPPER =================

    private OrderResponceDto mapToResponse(Order order) {

        OrderResponceDto response = new OrderResponceDto();

        response.setId(order.getId());
        response.setOrderStatus(order.getOrderStatus());

        response.setTotalAmount(
                order.getTotalAmount() == null
                        ? null
                        : order.getTotalAmount().doubleValue()
        );

        response.setPaymentStatus(order.getPaymentStatus());
        response.setOrderTime(order.getOrderTime());

        return response;
    }
}