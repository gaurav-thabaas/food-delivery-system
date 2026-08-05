package com.gaurav.food_delivery_system.dto.request;



import java.time.LocalDateTime;

import com.gaurav.food_delivery_system.enums.PaymentMethod;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDto {

    private Long addressId;
    private PaymentMethod paymentMethod;
}
