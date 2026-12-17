package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.PaymentRequestDto;
import com.gaurav.food_delivery_system.dto.responce.PaymentResponceDto;
import com.gaurav.food_delivery_system.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    // ================= CREATE PAYMENT =================

    @PostMapping("/order/{orderId}")
    public ResponseEntity<PaymentResponceDto> createPayment(
            @PathVariable Long orderId,
            @Valid @RequestBody PaymentRequestDto request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(paymentService.createPayment(orderId, request));
    }


    // ================= GET PAYMENT BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponceDto> getPaymentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                paymentService.getPaymentById(id)
        );
    }


    // ================= GET PAYMENT BY ORDER =================

    @GetMapping("/order/{orderId}")
    public ResponseEntity<PaymentResponceDto> getPaymentByOrderId(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                paymentService.getPaymentByOrderId(orderId)
        );
    }


    // ================= UPDATE PAYMENT =================

    @PutMapping("/{id}")
    public ResponseEntity<PaymentResponceDto> updatePayment(
            @PathVariable Long id,
            @Valid @RequestBody PaymentRequestDto request) {

        return ResponseEntity.ok(
                paymentService.updatePayment(id, request)
        );
    }


    // ================= DELETE PAYMENT =================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(
            @PathVariable Long id) {

        paymentService.deletePayment(id);

        return ResponseEntity.noContent().build();
    }
}
