package com.gaurav.food_delivery_system.dto.responce;

import com.gaurav.food_delivery_system.enums.OrderStatus;
import com.gaurav.food_delivery_system.enums.PaymentStatus;
import lombok.*;
import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder



public class OrderResponceDto {


    private Long id;
    private OrderStatus orderStatus;
    private Double totalAmount;
    private PaymentStatus paymentStatus;
    private LocalDateTime orderTime;
}
