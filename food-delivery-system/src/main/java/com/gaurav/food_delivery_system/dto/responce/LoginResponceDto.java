package com.gaurav.food_delivery_system.dto.responce;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponceDto {


    private String token;

    private Long userId;

    private String name;

    private String email;

    private String role;

    private Long expiresIn;
}
