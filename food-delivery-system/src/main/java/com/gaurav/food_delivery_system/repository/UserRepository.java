package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.dto.request.UserRequestDto;
import com.gaurav.food_delivery_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(Long phoneNumber);
}
