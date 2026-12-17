package com.gaurav.food_delivery_system.repository;

import com.gaurav.food_delivery_system.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByIdAndIsDeletedFalse(Long id);

    Optional<Payment> findByOrderIdAndIsDeletedFalse(Long orderId);

    Optional<Payment> findByTransactionIdAndIsDeletedFalse(String transactionId);
}