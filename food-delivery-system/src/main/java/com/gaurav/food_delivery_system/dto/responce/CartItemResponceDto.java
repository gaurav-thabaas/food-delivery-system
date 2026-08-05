package com.gaurav.food_delivery_system.dto.responce;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemResponceDto {


    private Long id;

    private Long menuItemId;

    private String menuItemName;

    private Integer quantity;

    private Double price;

    private Double totalPrice;
}
