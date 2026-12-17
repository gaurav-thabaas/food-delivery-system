package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.DeliveryPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeliveryPartnerRepository
        extends JpaRepository<DeliveryPartner, Long> {

    Optional<DeliveryPartner> findByIdAndIsDeletedFalse(Long id);

    Optional<DeliveryPartner> findByPhoneAndIsDeletedFalse(Long phone);

    Optional<DeliveryPartner> findByVehicleNumberAndIsDeletedFalse(
            String vehicleNumber
    );
}