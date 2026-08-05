package com.gaurav.food_delivery_system.dto.request;

import com.gaurav.food_delivery_system.enums.PaymentMethod;
import com.gaurav.food_delivery_system.enums.PaymentStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PaymentRequestDto {

    private Long id;
    private Double amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
    private String transactionId;
}
