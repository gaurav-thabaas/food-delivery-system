package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    Optional<Address> findByIdAndIsDeletedFalse(Long id);

    List<Address> findByUserIdAndIsDeletedFalse(Long userId);
}