package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    Optional<Review> findByIdAndIsDeletedFalse(Long id);

    List<Review> findByRestaurantIdAndIsDeletedFalse(Long restaurantId);

    List<Review> findByUserIdAndIsDeletedFalse(Long userId);
}