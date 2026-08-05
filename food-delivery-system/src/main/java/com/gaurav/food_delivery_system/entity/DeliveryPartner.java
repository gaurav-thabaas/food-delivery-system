package com.gaurav.food_delivery_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Table(name = "delivery_agent")
@AllArgsConstructor
@Builder
@Entity
public class DeliveryPartner extends BaseEntity{



    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotNull
    @Column(nullable = false, unique = true)
    private Long phone;
    @NotBlank
    @Column(nullable = false, unique = true)
    private String vehicleNumber;
    private Double currentLatitude;
    private Double currentLangitude;

    @Column(nullable = false)
    private String available;

    @OneToMany(mappedBy = "deliveryPartner",
            fetch = FetchType.LAZY)
    @Builder.Default
    private List<Order> orders = new ArrayList<>();
}
