package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.DeliveryPartnerRequestDto;
import com.gaurav.food_delivery_system.dto.responce.DeliveryPartnerResponseDto;
import com.gaurav.food_delivery_system.service.DeliveryPartnerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/delivery-partners")
public class DeliveryPartnerController {

    private final DeliveryPartnerService deliveryPartnerService;

    public DeliveryPartnerController(
            DeliveryPartnerService deliveryPartnerService
    ) {
        this.deliveryPartnerService = deliveryPartnerService;
    }


    // CREATE
    @PostMapping
    public ResponseEntity<DeliveryPartnerResponseDto> createDeliveryPartner(
            @Valid @RequestBody DeliveryPartnerRequestDto request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        deliveryPartnerService
                                .createDeliveryPartner(request)
                );
    }


    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<DeliveryPartnerResponseDto> getDeliveryPartnerById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                deliveryPartnerService
                        .getDeliveryPartnerById(id)
        );
    }


    // GET ALL
    @GetMapping
    public ResponseEntity<List<DeliveryPartnerResponseDto>>
    getAllDeliveryPartners() {

        return ResponseEntity.ok(
                deliveryPartnerService
                        .getAllDeliveryPartners()
        );
    }


    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<DeliveryPartnerResponseDto>
    updateDeliveryPartner(
            @PathVariable Long id,
            @Valid @RequestBody DeliveryPartnerRequestDto request
    ) {

        return ResponseEntity.ok(
                deliveryPartnerService
                        .updateDeliveryPartner(id, request)
        );
    }


    // SOFT DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeliveryPartner(
            @PathVariable Long id
    ) {

        deliveryPartnerService
                .deleteDeliveryPartner(id);

        return ResponseEntity.noContent().build();
    }
}