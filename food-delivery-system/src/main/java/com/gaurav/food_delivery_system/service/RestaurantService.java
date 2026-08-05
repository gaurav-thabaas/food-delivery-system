package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.RestaurantRequestDTO;
import com.gaurav.food_delivery_system.dto.responce.RestaurantResponseDTO;
import com.gaurav.food_delivery_system.entity.Restaurant;
import com.gaurav.food_delivery_system.entity.User;
import com.gaurav.food_delivery_system.enums.RestaurantStatus;
import com.gaurav.food_delivery_system.exception.ResourceAlreadyExistsException;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.RestaurantRepository;
import com.gaurav.food_delivery_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RestaurantService {

    final RestaurantRepository restaurantRepository;
    final UserRepository userRepository;
    @Autowired
    public RestaurantService(RestaurantRepository restaurantRepository,UserRepository userRepository)
    {
        this.restaurantRepository=restaurantRepository;
        this.userRepository=userRepository;
    }

    public RestaurantResponseDTO createRestaurant(RestaurantRequestDTO restaurantRequestDTO)
    {
        Restaurant restaurant=mapToRestaurant(restaurantRequestDTO);
        User owner =userRepository.findById(restaurantRequestDTO.getOwnerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        if (restaurantRepository.existsByEmail(restaurantRequestDTO.getEmail())) {
            throw new ResourceAlreadyExistsException("Restaurant email already exists");
        }

        if (restaurantRepository.existsByPhone(restaurantRequestDTO.getPhone())) {
            throw new ResourceAlreadyExistsException("Restaurant phone already exists");
        }
        restaurant.setStatus(RestaurantStatus.OPEN);
        restaurant.setOwner(owner);
        Restaurant save=restaurantRepository.save(restaurant);
        return mapToResponse(save);
    }
    public RestaurantResponseDTO getById(Long id)
    {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant not found with id : " + id));

        return mapToResponse(restaurant);
    }
    private Restaurant mapToRestaurant(RestaurantRequestDTO restaurantRequestDTO)
    {
        Restaurant restaurant=new Restaurant();

        restaurant.setName(restaurantRequestDTO.getName());
        restaurant.setEmail(restaurantRequestDTO.getEmail());
        restaurant.setPhone(restaurantRequestDTO.getPhone());
        restaurant.setDescription(restaurantRequestDTO.getDescription());
        restaurant.setClosingTime(restaurantRequestDTO.getClosingTime());
        restaurant.setOpeningTime(restaurantRequestDTO.getOpeningTime());
        return restaurant;
    }
    private RestaurantResponseDTO mapToResponse(Restaurant restaurant)
    {
        RestaurantResponseDTO restaurantResponseDTO=new RestaurantResponseDTO();
        restaurantResponseDTO.setName(restaurant.getName());
        restaurantResponseDTO.setEmail(restaurant.getEmail());
        restaurantResponseDTO.setId(restaurant.getId());
        restaurantResponseDTO.setDescription(restaurant.getDescription());
        restaurantResponseDTO.setStatus(restaurant.getStatus());
        restaurantResponseDTO.setClosingTime(restaurant.getClosingTime());
        restaurantResponseDTO.setOpeningTime(restaurant.getOpeningTime());
        restaurantResponseDTO.setPhoneNumber(restaurant.getPhone());
        restaurantResponseDTO.setStatus(restaurant.getStatus());
        restaurantResponseDTO.setRating(restaurant.getRating());
        return restaurantResponseDTO;
    }
}
