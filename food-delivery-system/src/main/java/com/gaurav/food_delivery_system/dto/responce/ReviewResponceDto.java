package com.gaurav.food_delivery_system.dto.responce;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ReviewResponceDto {


    private Long id;

    private Double rating;
    private String comment;

    private String userName;

    private LocalDateTime createdAt;
}
