package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.MenuItemRequestDto;
import com.gaurav.food_delivery_system.dto.responce.MenuItemResponceDto;
import com.gaurav.food_delivery_system.dto.responce.RestaurantResponseDTO;
import com.gaurav.food_delivery_system.entity.MenuItem;
import com.gaurav.food_delivery_system.entity.Restaurant;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.MenuItemRepository;
import com.gaurav.food_delivery_system.repository.RestaurantRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuItemService {

    MenuItemRepository menuItemRepository;
    RestaurantRepository restaurantRepository;
    public MenuItemService(MenuItemRepository menuItemRepository,
                           RestaurantRepository restaurantRepository)
    {
        this.menuItemRepository=menuItemRepository;
        this.restaurantRepository=restaurantRepository;
    }
    @Transactional
    public MenuItemResponceDto createMenuItem(MenuItemRequestDto request,Long id)
    {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant not found with id : " + id));

        MenuItem menuItem=mapToMenu(request);
        menuItem.setRestaurant(restaurant);
        MenuItem menuItem1=menuItemRepository.save(menuItem);
        return mapToResponse(menuItem1);
    }
    public List<MenuItemResponceDto> getAllMenuItems(Long id)
    {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant not found with id : " + id));

        List<MenuItem> menuItems =
                menuItemRepository.findByRestaurantIdAndIsDeletedFalse(id);


        return menuItems.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public MenuItemResponceDto updateMenu(Long restaurantId,Long menu_itemId,MenuItemRequestDto requestDto)
    {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Restaurant not found with id : " + restaurantId));

        MenuItem menuItem=menuItemRepository.findById(menu_itemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("MenuItem not found with id : " + menu_itemId));

        if (!menuItem.getRestaurant().getId().equals(restaurantId)) {
            throw new ResourceNotFoundException(
                    "MenuItem does not belong to this restaurant");
        }


        menuItem.setName(requestDto.getName());
        menuItem.setPrice(requestDto.getPrice());
        menuItem.setCategory(requestDto.getCategory());
        menuItem.setImageUrl(requestDto.getImageUrl());
        menuItem.setDescription(requestDto.getDescription());
        menuItem.setAvailable(requestDto.getAvailable());

        MenuItem response=menuItemRepository.save(menuItem);

        return mapToResponse(response);
    }
    public void deleteById(Long restaurantId,Long id)
    {
        Restaurant restaurant=restaurantRepository.findById(restaurantId)
                     .orElseThrow(() ->
                          new ResourceNotFoundException("Restaurant not found with id : " + restaurantId));
        MenuItem menuItem=menuItemRepository.findById(id)
                       .orElseThrow(() ->
                            new ResourceNotFoundException("MenuItem not found with id : " + id));
        if (!menuItem.getRestaurant().getId().equals(restaurantId)) {
            throw new ResourceNotFoundException(
                    "MenuItem does not belong to this restaurant");
        }
        menuItem.setIsDeleted(true);
        menuItemRepository.save(menuItem);
    }

    public MenuItem mapToMenu(MenuItemRequestDto request)
    {
        MenuItem menuItem=new MenuItem();

        menuItem.setName(request.getName());
        menuItem.setPrice(request.getPrice());
        menuItem.setAvailable(request.getAvailable());
        menuItem.setDescription(request.getDescription());
        menuItem.setImageUrl(request.getImageUrl());
        menuItem.setCategory(request.getCategory());

        return menuItem;
    }
    public MenuItemResponceDto mapToResponse(MenuItem menuItem)
    {
        MenuItemResponceDto response=new  MenuItemResponceDto();
        response.setName(menuItem.getName());
        response.setId(menuItem.getId());
        response.setAvailable(menuItem.getAvailable());
        response.setCategory(menuItem.getCategory());
        response.setImageUrl(menuItem.getImageUrl());
        response.setPrice(menuItem.getPrice());
        response.setDescription(menuItem.getDescription());
        return response;
    }

}
