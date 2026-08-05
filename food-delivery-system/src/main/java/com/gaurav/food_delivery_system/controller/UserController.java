package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.UserRequestDto;
import com.gaurav.food_delivery_system.dto.responce.UserResponceDto;
import com.gaurav.food_delivery_system.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.executable.ValidateOnExecution;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private  final UserService userService;
    UserController(UserService userService)
    {
        this.userService=userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponceDto>  createUser(@Valid @RequestBody UserRequestDto userRequestDto)
    {
        UserResponceDto userResponceDto=userService.createUser(userRequestDto);
        return ResponseEntity.ok(userResponceDto);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<UserResponceDto> userGetById(@Valid @PathVariable Long id)
    {
        return ResponseEntity.ok(userService.getUserById(id));
    }
    @GetMapping
    public ResponseEntity<List<UserResponceDto>> getAllUsers() {

        List<UserResponceDto> response = userService.getAllUsers();
        return ResponseEntity.ok(response);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<UserResponceDto> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequestDto requestDto)
    {
        UserResponceDto response = userService.updateUser(id, requestDto);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully.");
    }


}
