package com.gaurav.food_delivery_system.dto.responce;


import com.gaurav.food_delivery_system.enums.PaymentMethod;
import com.gaurav.food_delivery_system.enums.PaymentStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PaymentResponceDto {

    private Long id;
    private Double amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
    private String transactionId;
}
