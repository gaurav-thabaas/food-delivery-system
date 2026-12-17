package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    boolean existsByPhone(Long phoneNumber);

    Optional<User> findByIdAndIsDeletedFalse(Long userId);

    Optional<User> findByEmailAndIsDeletedFalse(String email);
}