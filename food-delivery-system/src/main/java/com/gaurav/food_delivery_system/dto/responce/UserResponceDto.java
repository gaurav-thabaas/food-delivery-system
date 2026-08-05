package com.gaurav.food_delivery_system.dto.responce;

import com.gaurav.food_delivery_system.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UserResponceDto {
    private Long id;
    private String name;
    private String email;
    private Long phoneNumber;
    private Role role;
}
