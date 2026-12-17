package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.AddressRequestDto;
import com.gaurav.food_delivery_system.dto.responce.AddressResponceDto;
import com.gaurav.food_delivery_system.entity.Address;
import com.gaurav.food_delivery_system.entity.User;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.AddressRepository;
import com.gaurav.food_delivery_system.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressService(AddressRepository addressRepository,
                          UserRepository userRepository) {
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    // ================= CREATE ADDRESS =================

    @Transactional
    public AddressResponceDto createAddress(
            Long userId,
            AddressRequestDto request) {

        User user = userRepository
                .findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Address address = new Address();

        address.setHouseNumber(request.getHouseNumber());
        address.setStreetName(request.getStreetName());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setCountry(request.getCountry());
        address.setPincode(request.getPincode());
        address.setUser(user);

        Address savedAddress = addressRepository.save(address);

        return mapToResponse(savedAddress);
    }


    // ================= GET BY ID =================

    public AddressResponceDto getAddressById(Long id) {

        Address address = addressRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Address not found"));

        return mapToResponse(address);
    }


    // ================= GET USER ADDRESSES =================

    public List<AddressResponceDto> getUserAddresses(Long userId) {

        userRepository
                .findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return addressRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // ================= UPDATE =================

    @Transactional
    public AddressResponceDto updateAddress(
            Long id,
            AddressRequestDto request) {

        Address address = addressRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Address not found"));

        if (request.getHouseNumber() != null) {
            address.setHouseNumber(request.getHouseNumber());
        }

        if (request.getStreetName() != null) {
            address.setStreetName(request.getStreetName());
        }

        if (request.getCity() != null) {
            address.setCity(request.getCity());
        }

        if (request.getState() != null) {
            address.setState(request.getState());
        }

        if (request.getCountry() != null) {
            address.setCountry(request.getCountry());
        }

        if (request.getPincode() != null) {
            address.setPincode(request.getPincode());
        }

        Address updatedAddress = addressRepository.save(address);

        return mapToResponse(updatedAddress);
    }


    // ================= DELETE =================

    @Transactional
    public void deleteAddress(Long id) {

        Address address = addressRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Address not found"));

        address.setIsDeleted(true);

        addressRepository.save(address);
    }


    // ================= MAPPER =================

    private AddressResponceDto mapToResponse(Address address) {

        AddressResponceDto response = new AddressResponceDto();

        response.setId(address.getId());
        response.setHouseNumber(address.getHouseNumber());
        response.setStreetName(address.getStreetName());
        response.setCity(address.getCity());
        response.setState(address.getState());
        response.setCountry(address.getCountry());
        response.setPincode(address.getPincode());

        return response;
    }
}