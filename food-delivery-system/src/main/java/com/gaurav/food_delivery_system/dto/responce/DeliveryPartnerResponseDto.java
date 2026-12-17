package com.gaurav.food_delivery_system.dto.responce;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryPartnerResponseDto {

    private Long id;

    private String name;

    private Long phone;

    private String vehicleNumber;

    private Double currentLatitude;

    private Double currentLangitude;

    private String available;
}