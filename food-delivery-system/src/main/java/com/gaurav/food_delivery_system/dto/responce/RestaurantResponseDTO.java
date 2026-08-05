package com.gaurav.food_delivery_system.dto.responce;

import java.time.LocalDateTime;
import java.time.LocalTime;

import com.gaurav.food_delivery_system.enums.RestaurantStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantResponseDTO {

    private Long id;
    private String name;
    private String description;
    private Long phoneNumber;
    private String email;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private RestaurantStatus status;
    private Double rating;

}
