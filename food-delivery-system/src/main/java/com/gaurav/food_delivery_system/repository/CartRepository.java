package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart,Long> {
    Optional<Cart> findByUserIdAndIsDeletedFalse(Long userId);

}
