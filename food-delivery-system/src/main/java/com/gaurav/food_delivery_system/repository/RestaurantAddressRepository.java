package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.Restaurant;
import com.gaurav.food_delivery_system.entity.RestaurantAddress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RestaurantAddressRepository extends JpaRepository<RestaurantAddress ,Long> {


    Optional<RestaurantAddress> findByRestaurantId(Long restaurantId);
}
