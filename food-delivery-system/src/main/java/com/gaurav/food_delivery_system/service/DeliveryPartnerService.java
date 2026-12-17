package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.DeliveryPartnerRequestDto;
import com.gaurav.food_delivery_system.dto.responce.DeliveryPartnerResponseDto;
import com.gaurav.food_delivery_system.entity.DeliveryPartner;
import com.gaurav.food_delivery_system.exception.ResourceAlreadyExistsException;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.DeliveryPartnerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliveryPartnerService {

    private final DeliveryPartnerRepository deliveryPartnerRepository;

    public DeliveryPartnerService(
            DeliveryPartnerRepository deliveryPartnerRepository
    ) {
        this.deliveryPartnerRepository = deliveryPartnerRepository;
    }


    // ================= CREATE =================

    @Transactional
    public DeliveryPartnerResponseDto createDeliveryPartner(
            DeliveryPartnerRequestDto request
    ) {

        if (deliveryPartnerRepository
                .findByPhoneAndIsDeletedFalse(request.getPhone())
                .isPresent()) {

            throw new ResourceAlreadyExistsException(
                    "Delivery partner with this phone already exists"
            );
        }


        if (deliveryPartnerRepository
                .findByVehicleNumberAndIsDeletedFalse(
                        request.getVehicleNumber())
                .isPresent()) {

            throw new ResourceAlreadyExistsException(
                    "Vehicle number already exists"
            );
        }


        DeliveryPartner deliveryPartner =
                new DeliveryPartner();

        deliveryPartner.setName(request.getName());
        deliveryPartner.setPhone(request.getPhone());
        deliveryPartner.setVehicleNumber(
                request.getVehicleNumber()
        );
        deliveryPartner.setCurrentLatitude(
                request.getCurrentLatitude()
        );
        deliveryPartner.setCurrentLangitude(
                request.getCurrentLangitude()
        );
        deliveryPartner.setAvailable(
                request.getAvailable()
        );


        DeliveryPartner saved =
                deliveryPartnerRepository.save(deliveryPartner);

        return mapToResponse(saved);
    }


    // ================= GET BY ID =================

    public DeliveryPartnerResponseDto getDeliveryPartnerById(
            Long id
    ) {

        DeliveryPartner deliveryPartner =
                deliveryPartnerRepository
                        .findByIdAndIsDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Delivery partner not found with id : "
                                                + id
                                )
                        );

        return mapToResponse(deliveryPartner);
    }


    // ================= GET ALL =================

    public List<DeliveryPartnerResponseDto> getAllDeliveryPartners() {

        return deliveryPartnerRepository
                .findAll()
                .stream()
                .filter(partner ->
                        !Boolean.TRUE.equals(
                                partner.getIsDeleted()
                        )
                )
                .map(this::mapToResponse)
                .toList();
    }


    // ================= UPDATE =================

    @Transactional
    public DeliveryPartnerResponseDto updateDeliveryPartner(
            Long id,
            DeliveryPartnerRequestDto request
    ) {

        DeliveryPartner deliveryPartner =
                deliveryPartnerRepository
                        .findByIdAndIsDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Delivery partner not found with id : "
                                                + id
                                )
                        );


        deliveryPartnerRepository
                .findByPhoneAndIsDeletedFalse(request.getPhone())
                .ifPresent(existing -> {

                    if (!existing.getId().equals(id)) {

                        throw new ResourceAlreadyExistsException(
                                "Phone number already exists"
                        );
                    }
                });


        deliveryPartnerRepository
                .findByVehicleNumberAndIsDeletedFalse(
                        request.getVehicleNumber()
                )
                .ifPresent(existing -> {

                    if (!existing.getId().equals(id)) {

                        throw new ResourceAlreadyExistsException(
                                "Vehicle number already exists"
                        );
                    }
                });


        deliveryPartner.setName(request.getName());
        deliveryPartner.setPhone(request.getPhone());
        deliveryPartner.setVehicleNumber(
                request.getVehicleNumber()
        );
        deliveryPartner.setCurrentLatitude(
                request.getCurrentLatitude()
        );
        deliveryPartner.setCurrentLangitude(
                request.getCurrentLangitude()
        );
        deliveryPartner.setAvailable(
                request.getAvailable()
        );


        DeliveryPartner updated =
                deliveryPartnerRepository.save(deliveryPartner);

        return mapToResponse(updated);
    }


    // ================= SOFT DELETE =================

    @Transactional
    public void deleteDeliveryPartner(Long id) {

        DeliveryPartner deliveryPartner =
                deliveryPartnerRepository
                        .findByIdAndIsDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Delivery partner not found with id : "
                                                + id
                                )
                        );


        deliveryPartner.setIsDeleted(true);

        deliveryPartnerRepository.save(deliveryPartner);
    }


    // ================= MAPPER =================

    private DeliveryPartnerResponseDto mapToResponse(
            DeliveryPartner deliveryPartner
    ) {

        DeliveryPartnerResponseDto response =
                new DeliveryPartnerResponseDto();

        response.setId(deliveryPartner.getId());
        response.setName(deliveryPartner.getName());
        response.setPhone(deliveryPartner.getPhone());
        response.setVehicleNumber(
                deliveryPartner.getVehicleNumber()
        );
        response.setCurrentLatitude(
                deliveryPartner.getCurrentLatitude()
        );
        response.setCurrentLangitude(
                deliveryPartner.getCurrentLangitude()
        );
        response.setAvailable(
                deliveryPartner.getAvailable()
        );

        return response;
    }
}