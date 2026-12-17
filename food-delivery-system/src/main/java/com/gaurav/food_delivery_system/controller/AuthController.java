package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.LoginRequestDto;
import com.gaurav.food_delivery_system.dto.responce.LoginResponceDto;
import com.gaurav.food_delivery_system.security.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponceDto> login(
            @Valid @RequestBody LoginRequestDto request) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }
}