package com.gaurav.food_delivery_system.dto.request;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemRequestDto {

    private Long menuItemId;

    private Integer quantity;
}
