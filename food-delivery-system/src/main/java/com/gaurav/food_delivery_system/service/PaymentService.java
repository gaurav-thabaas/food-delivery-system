package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.PaymentRequestDto;
import com.gaurav.food_delivery_system.dto.responce.PaymentResponceDto;
import com.gaurav.food_delivery_system.entity.Order;
import com.gaurav.food_delivery_system.entity.Payment;
import com.gaurav.food_delivery_system.exception.ResourceAlreadyExistsException;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.OrderRepository;
import com.gaurav.food_delivery_system.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    // ================= CREATE PAYMENT =================

    @Transactional
    public PaymentResponceDto createPayment(
            Long orderId,
            PaymentRequestDto request) {

        Order order = orderRepository
                .findByIdAndIsDeletedFalse(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        if (paymentRepository.findByOrderIdAndIsDeletedFalse(orderId).isPresent()) {
            throw new ResourceAlreadyExistsException(
                    "Payment already exists for this order"
            );
        }

        if (paymentRepository
                .findByTransactionIdAndIsDeletedFalse(request.getTransactionId())
                .isPresent()) {

            throw new ResourceAlreadyExistsException(
                    "Transaction ID already exists"
            );
        }

        if (request.getAmount() == null || request.getAmount() <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than 0"
            );
        }

        Payment payment = new Payment();

        payment.setAmount(request.getAmount().intValue());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentStatus(request.getStatus());
        payment.setTransactionId(request.getTransactionId());
        payment.setOrder(order);

        Payment savedPayment = paymentRepository.save(payment);

        return mapToResponse(savedPayment);
    }


    // ================= GET PAYMENT BY ID =================

    public PaymentResponceDto getPaymentById(Long id) {

        Payment payment = paymentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found"));

        return mapToResponse(payment);
    }


    // ================= GET PAYMENT BY ORDER =================

    public PaymentResponceDto getPaymentByOrderId(Long orderId) {

        Payment payment = paymentRepository
                .findByOrderIdAndIsDeletedFalse(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found for this order"));

        return mapToResponse(payment);
    }


    // ================= UPDATE PAYMENT =================

    @Transactional
    public PaymentResponceDto updatePayment(
            Long id,
            PaymentRequestDto request) {

        Payment payment = paymentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found"));

        if (request.getTransactionId() != null &&
                !request.getTransactionId()
                        .equals(payment.getTransactionId())) {

            if (paymentRepository
                    .findByTransactionIdAndIsDeletedFalse(
                            request.getTransactionId())
                    .isPresent()) {

                throw new ResourceAlreadyExistsException(
                        "Transaction ID already exists"
                );
            }

            payment.setTransactionId(request.getTransactionId());
        }

        if (request.getAmount() != null) {
            if (request.getAmount() <= 0) {
                throw new IllegalArgumentException(
                        "Amount must be greater than 0"
                );
            }

            payment.setAmount(request.getAmount().intValue());
        }

        if (request.getPaymentMethod() != null) {
            payment.setPaymentMethod(request.getPaymentMethod());
        }

        if (request.getStatus() != null) {
            payment.setPaymentStatus(request.getStatus());
        }

        Payment updatedPayment = paymentRepository.save(payment);

        return mapToResponse(updatedPayment);
    }


    // ================= DELETE PAYMENT =================

    @Transactional
    public void deletePayment(Long id) {

        Payment payment = paymentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found"));

        payment.setIsDeleted(true);

        paymentRepository.save(payment);
    }


    // ================= MAPPER =================

    private PaymentResponceDto mapToResponse(Payment payment) {

        PaymentResponceDto response = new PaymentResponceDto();

        response.setId(payment.getId());
        response.setAmount(
                payment.getAmount() == null
                        ? null
                        : payment.getAmount().doubleValue()
        );
        response.setPaymentMethod(payment.getPaymentMethod());
        response.setStatus(payment.getPaymentStatus());
        response.setTransactionId(payment.getTransactionId());

        return response;
    }
}