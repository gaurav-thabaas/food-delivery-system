package com.gaurav.food_delivery_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Builder
@Entity
@Table(name = "menu_items")
public class MenuItem extends BaseEntity{



    @NotBlank(message = "Menu item name is required")
    @Column(nullable = false)
    private String name;



//    @NotNull(message = "Quantity is required")
//    @PositiveOrZero(message = "Quantity cannot be negative")
//    private Integer quantity;


    @NotBlank(message = "Description is required")
    @Column(nullable = false)
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @Column(nullable = false)
    @NotBlank(message = "Image URL is required")
    private String imageUrl;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    @Column(nullable = false)
    private Double price;


    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category cannot exceed 100 characters")
    @Column(nullable = false)
    private String category;

    @NotNull
    @Column(nullable = false)
    private Boolean available;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;
}
