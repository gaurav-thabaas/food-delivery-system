package com.gaurav.food_delivery_system.repository;


import com.gaurav.food_delivery_system.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant,Long> {

    boolean existsByEmail(String email);
    boolean existsByPhone(Long phone);

    Optional<Restaurant> findByIdAndIsDeletedFalse(Long id);

}
