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
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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

    @Transactional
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
    @Transactional
    public RestaurantResponseDTO updateRestaurant(Long id, RestaurantRequestDTO requestDTO)
    {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant not found with id : " + id));

        // Email duplicate check
        if (!restaurant.getEmail().equals(requestDTO.getEmail())
                && restaurantRepository.existsByEmail(requestDTO.getEmail()))
        {
            throw new ResourceAlreadyExistsException("Restaurant email already exists");
        }

        // Phone duplicate check
        if (!restaurant.getPhone().equals(requestDTO.getPhone())
                && restaurantRepository.existsByPhone(requestDTO.getPhone()))
        {
            throw new ResourceAlreadyExistsException("Restaurant phone already exists");
        }

        // Update fields
        restaurant.setName(requestDTO.getName());
        restaurant.setDescription(requestDTO.getDescription());
        restaurant.setEmail(requestDTO.getEmail());
        restaurant.setPhone(requestDTO.getPhone());
        restaurant.setOpeningTime(requestDTO.getOpeningTime());
        restaurant.setClosingTime(requestDTO.getClosingTime());

        Restaurant updatedRestaurant = restaurantRepository.save(restaurant);

        return mapToResponse(updatedRestaurant);
    }


    public List<RestaurantResponseDTO> getAllRestaurants() {

        List<Restaurant> restaurants = restaurantRepository.findAll();

        return restaurants.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteRestaurant(Long id) {

        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Restaurant not found with id : " + id));

        restaurant.setIsDeleted(true);

        restaurantRepository.save(restaurant);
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
        restaurantResponseDTO.setPhone(restaurant.getPhone());
        restaurantResponseDTO.setStatus(restaurant.getStatus());
        restaurantResponseDTO.setRating(restaurant.getRating());
        return restaurantResponseDTO;
    }
}
