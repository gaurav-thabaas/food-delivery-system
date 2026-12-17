package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    Optional<OrderItem> findByIdAndIsDeletedFalse(Long id);

    List<OrderItem> findByOrderIdAndIsDeletedFalse(Long orderId);

    List<OrderItem> findByMenuItemIdAndIsDeletedFalse(Long menuItemId);
}