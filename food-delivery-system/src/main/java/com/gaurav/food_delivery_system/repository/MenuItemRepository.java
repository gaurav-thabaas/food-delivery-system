package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {


    Optional<MenuItem> findByIdAndIsDeletedFalse(Long id);

    List<MenuItem> findByRestaurantIdAndIsDeletedFalse(Long restaurantId);
}