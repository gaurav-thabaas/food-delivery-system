package com.gaurav.food_delivery_system.dto.responce;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class MenuItemResponceDto {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private Boolean available;
    private  String imageUrl;
    private Integer Category;
}
