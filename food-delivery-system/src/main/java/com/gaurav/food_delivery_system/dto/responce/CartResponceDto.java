package com.gaurav.food_delivery_system.dto.responce;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CartResponceDto {

    private Long id;

    private List<CartItemResponceDto> cartItems;
    private Double totalAmount;

}
