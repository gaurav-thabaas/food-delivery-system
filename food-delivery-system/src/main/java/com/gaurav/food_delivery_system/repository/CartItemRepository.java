package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    Optional<CartItem> findByIdAndCartIdAndIsDeletedFalse(Long id, Long cartId);

    Optional<CartItem> findByCartIdAndMenuItemIdAndIsDeletedFalse(
            Long cartId,
            Long menuItemId
    );

}
