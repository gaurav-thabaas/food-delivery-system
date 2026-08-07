package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.MenuItem;
import com.gaurav.food_delivery_system.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem,Long> {

    List<MenuItem> findByRestaurant(Restaurant restaurant);
    List<MenuItem> findByRestaurantIdAndIsDeletedFalse(Long id);


}
