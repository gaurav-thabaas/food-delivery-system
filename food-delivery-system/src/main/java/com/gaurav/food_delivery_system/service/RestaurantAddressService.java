package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.RestaurantAddressRequestDTO;
import com.gaurav.food_delivery_system.dto.responce.RestaurantAddressResponseDTO;
import com.gaurav.food_delivery_system.dto.responce.RestaurantResponseDTO;
import com.gaurav.food_delivery_system.entity.Restaurant;
import com.gaurav.food_delivery_system.entity.RestaurantAddress;
import com.gaurav.food_delivery_system.exception.ResourceAlreadyExistsException;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.RestaurantAddressRepository;
import com.gaurav.food_delivery_system.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RestaurantAddressService {

    RestaurantAddressRepository restaurantAddressRepository;
    RestaurantRepository restaurantRepository;
    public RestaurantAddressService(RestaurantAddressRepository restaurantAddressRepository,
                                    RestaurantRepository restaurantRepository)
    {
        this.restaurantAddressRepository=restaurantAddressRepository;
        this.restaurantRepository=restaurantRepository;

    }

    public RestaurantAddressResponseDTO createAddress(Long restaurantId, RestaurantAddressRequestDTO requestDTO)
    {
        if (restaurantAddressRepository.findByRestaurantId(restaurantId).isPresent()) {
            throw new ResourceAlreadyExistsException(
                    "Address already exists for this restaurant");
        }
        Restaurant restaurant=restaurantRepository.findById(restaurantId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Restaurant Id Not Fount "+restaurantId));

        RestaurantAddress restaurantAddress=mapToAddress(requestDTO);
        restaurantAddress.setRestaurant(restaurant);
        RestaurantAddress restaurantAddress1=restaurantAddressRepository.save(restaurantAddress);
        return mapToDto(restaurantAddress1);
    }

    public RestaurantAddressResponseDTO getAddress(Long id)
    {
        Restaurant restaurant=restaurantRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Restaurant Id Not Fount "+id));

        RestaurantAddress restaurantAddress =
                restaurantAddressRepository.findByRestaurantId(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Address not exists for this restaurant"));

        return mapToDto(restaurantAddress);
    }

    public RestaurantAddressResponseDTO updateRestaurantAddressById(Long id,
                                                                    RestaurantAddressRequestDTO requestDTO)
    {
        Restaurant restaurant=restaurantRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Restaurant Not found by Id"+id));
        RestaurantAddress restaurantAddress=restaurantAddressRepository.findByRestaurantId(id).
                orElseThrow(()->
                        new ResourceNotFoundException("Restaurant Address Not found By id"+id));
        restaurantAddress.setPincode(requestDTO.getPincode());
        restaurantAddress.setLatitude(requestDTO.getLatitude());
        restaurantAddress.setArea(requestDTO.getArea());
        restaurantAddress.setCity(requestDTO.getCity());
        restaurantAddress.setCountry(requestDTO.getCountry());
        restaurantAddress.setLandmark(requestDTO.getLandmark());
        restaurantAddress.setBuildingName(requestDTO.getBuildingName());
        restaurantAddress.setUpdatedAt(LocalDateTime.now());
        restaurantAddress.setLongitude(requestDTO.getLongitude());
        restaurantAddress.setStreet(requestDTO.getStreet());
        restaurantAddress.setState(requestDTO.getState());
        RestaurantAddress restaurantAddress1=restaurantAddressRepository.save(restaurantAddress);
        return  mapToDto(restaurantAddress1);
    }
    public RestaurantAddress mapToAddress(RestaurantAddressRequestDTO requestDTO)
    {
        RestaurantAddress restaurantAddress=new RestaurantAddress();


        restaurantAddress.setArea(requestDTO.getArea());
        restaurantAddress.setCity(requestDTO.getCity());
        restaurantAddress.setCountry(requestDTO.getCountry());
        restaurantAddress.setBuildingName(requestDTO.getBuildingName());
        restaurantAddress.setLongitude(requestDTO.getLongitude());
        restaurantAddress.setLatitude(requestDTO.getLatitude());
        restaurantAddress.setState(requestDTO.getState());
        restaurantAddress.setStreet(requestDTO.getStreet());
        restaurantAddress.setLandmark(requestDTO.getLandmark());
        restaurantAddress.setPincode(requestDTO.getPincode());
        return restaurantAddress;
    }
    public RestaurantAddressResponseDTO mapToDto(RestaurantAddress restaurantAddress)
    {
        RestaurantAddressResponseDTO  response=new RestaurantAddressResponseDTO();
        response.setId(restaurantAddress.getId());
        response.setBuildingName(restaurantAddress.getBuildingName());
        response.setLatitude(restaurantAddress.getLatitude());
        response.setArea(restaurantAddress.getArea());
        response.setCity(restaurantAddress.getCity());
        response.setCountry(restaurantAddress.getCountry());
        response.setState(restaurantAddress.getState());
        response.setPincode(restaurantAddress.getPincode());
        response.setStreet(restaurantAddress.getStreet());
        response.setLandmark(restaurantAddress.getLandmark());
        response.setLongitude(restaurantAddress.getLongitude());
        return response;
    }

}
