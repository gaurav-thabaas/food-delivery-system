package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.AddressRequestDto;
import com.gaurav.food_delivery_system.dto.responce.AddressResponceDto;
import com.gaurav.food_delivery_system.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }


    // ================= CREATE =================

    @PostMapping("/user/{userId}")
    public ResponseEntity<AddressResponceDto> createAddress(
            @PathVariable Long userId,
            @Valid @RequestBody AddressRequestDto request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(addressService.createAddress(userId, request));
    }


    // ================= GET BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<AddressResponceDto> getAddressById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                addressService.getAddressById(id)
        );
    }


    // ================= GET USER ADDRESSES =================

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AddressResponceDto>> getUserAddresses(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                addressService.getUserAddresses(userId)
        );
    }


    // ================= UPDATE =================

    @PutMapping("/{id}")
    public ResponseEntity<AddressResponceDto> updateAddress(
            @PathVariable Long id,
            @Valid @RequestBody AddressRequestDto request) {

        return ResponseEntity.ok(
                addressService.updateAddress(id, request)
        );
    }


    // ================= DELETE =================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable Long id) {

        addressService.deleteAddress(id);

        return ResponseEntity.noContent().build();
    }
}