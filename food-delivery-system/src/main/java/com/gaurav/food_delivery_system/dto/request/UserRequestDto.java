package com.gaurav.food_delivery_system.dto.request;


import com.gaurav.food_delivery_system.enums.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UserRequestDto {


    @NotBlank
    private String name;
    @Email
    @NotBlank
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 20)
    private String password;
    @NotNull(message = "Phone  is required")
    @Column(unique = true, nullable = false)
    private Long phone;


}
