package com.gaurav.food_delivery_system.dto.request;

import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantRequestDTO {


    private String name;
    private String description;
    private Long phone;
    private String email;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private Long ownerId;


}
