package com.gaurav.food_delivery_system.entity;

import com.gaurav.food_delivery_system.enums.PaymentMethod;
import com.gaurav.food_delivery_system.enums.PaymentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Table(name = "payment")
@Builder
@Entity
public class Payment extends BaseEntity{


    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than 0")
    @Column(nullable = false)
    private Integer amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;

    @NotBlank(message = "Transaction ID is required")
    @Column(nullable = false, unique = true)
    private String transactionId;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private Order order;
}
