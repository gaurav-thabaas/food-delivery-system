package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.RestaurantRequestDTO;
import com.gaurav.food_delivery_system.dto.responce.RestaurantResponseDTO;
import com.gaurav.food_delivery_system.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    private final RestaurantService restaurantService;
    public RestaurantController(RestaurantService restaurantService)
    {
        this.restaurantService=restaurantService;
    }

    @PostMapping
    public ResponseEntity<RestaurantResponseDTO> createRestaurant(@Valid @RequestBody RestaurantRequestDTO restaurantRequestDTO)
    {
        RestaurantResponseDTO restaurantResponseDTO=restaurantService.createRestaurant(restaurantRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(restaurantResponseDTO);
    }
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantResponseDTO> getRestaurantById(@Valid @PathVariable Long id)
    {
        RestaurantResponseDTO response=restaurantService.getById(id);
        return ResponseEntity.ok(response);
    }
    @PostMapping
    public ResponseEntity<RestaurantResponseDTO> updateRestaurant(@PathVariable Long id,)
}
