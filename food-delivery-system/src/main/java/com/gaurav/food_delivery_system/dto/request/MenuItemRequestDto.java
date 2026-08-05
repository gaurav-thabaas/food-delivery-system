package com.gaurav.food_delivery_system.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class MenuItemRequestDto {

    private String name;
    private String description;
    private Double price;
    private Boolean available;
    private  String imageUrl;
    private Integer Category;
}
