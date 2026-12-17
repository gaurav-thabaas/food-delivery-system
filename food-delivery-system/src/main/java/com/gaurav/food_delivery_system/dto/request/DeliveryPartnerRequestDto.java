package com.gaurav.food_delivery_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryPartnerRequestDto {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Phone is required")
    private Long phone;

    @NotBlank(message = "Vehicle number is required")
    private String vehicleNumber;

    private Double currentLatitude;

    private Double currentLangitude;

    @NotBlank(message = "Availability is required")
    private String available;
}