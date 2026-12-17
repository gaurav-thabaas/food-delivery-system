package com.gaurav.food_delivery_system.dto.responce;

import com.gaurav.food_delivery_system.enums.Role;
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
    private Role role;
}