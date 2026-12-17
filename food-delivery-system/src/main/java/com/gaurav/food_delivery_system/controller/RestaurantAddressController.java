package com.gaurav.food_delivery_system.controller;


import com.gaurav.food_delivery_system.dto.request.RestaurantAddressRequestDTO;
import com.gaurav.food_delivery_system.dto.responce.RestaurantAddressResponseDTO;
import com.gaurav.food_delivery_system.dto.responce.RestaurantResponseDTO;
import com.gaurav.food_delivery_system.service.RestaurantAddressService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurantAddress")
public class RestaurantAddressController{

    RestaurantAddressService restaurantAddressService;
    RestaurantAddressController(RestaurantAddressService restaurantAddressService)
    {
        this.restaurantAddressService=restaurantAddressService;
    }

    @PostMapping("/restaurant/{restaurant}")
    public ResponseEntity<RestaurantAddressResponseDTO>  createAddress(@PathVariable  Long restaurantid,
                                                                       @Valid @RequestBody RestaurantAddressRequestDTO requestDTO)
    {
        RestaurantAddressResponseDTO responseDT=restaurantAddressService.createAddress(restaurantid,requestDTO);
        return ResponseEntity.ok(responseDT);
    }

    @GetMapping("/restaurant/{restaurant}/Address")
    public ResponseEntity<RestaurantAddressResponseDTO> getAddressByRestaurantId(@PathVariable Long id)
    {
        RestaurantAddressResponseDTO response=restaurantAddressService.getAddress(id);
        return ResponseEntity.ok(response);
    }
    @PutMapping("/update/{restaurantAddressById}/Address")
    public ResponseEntity<RestaurantAddressResponseDTO> updateAddressById(@PathVariable Long id,
                                                                          @Valid @RequestBody RestaurantAddressRequestDTO requestDto)
    {
        RestaurantAddressResponseDTO responseDto=restaurantAddressService.updateRestaurantAddressById(id,requestDto);
        return ResponseEntity.ok(responseDto);
    }

}
