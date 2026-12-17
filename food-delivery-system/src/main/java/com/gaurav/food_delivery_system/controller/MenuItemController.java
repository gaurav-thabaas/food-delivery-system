package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.MenuItemRequestDto;
import com.gaurav.food_delivery_system.dto.responce.MenuItemResponceDto;
import com.gaurav.food_delivery_system.dto.responce.RestaurantResponseDTO;
import com.gaurav.food_delivery_system.entity.Restaurant;
import com.gaurav.food_delivery_system.service.MenuItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
public class MenuItemController {

    final MenuItemService menuItemService;
    @Autowired
    public MenuItemController(MenuItemService menuItemService)
    {
        this.menuItemService=menuItemService;
    }


    @PostMapping("/restaurants/{restaurantId}/menu-items")
    public ResponseEntity<MenuItemResponceDto> createMenu(
            @Valid @RequestBody MenuItemRequestDto request,
            @PathVariable("restaurantId") Long restaurantId) {

        MenuItemResponceDto response =
                menuItemService.createMenuItem(request, restaurantId);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<MenuItemResponceDto>> getAll(
            @PathVariable Long restaurantId) {

        List<MenuItemResponceDto> responseList =
                menuItemService.getAllMenuItems(restaurantId);

        return ResponseEntity.ok(responseList);
    }
    @PutMapping("/restaurant/{restaurant}/menu-item/{id}")
    public ResponseEntity<MenuItemResponceDto> updateMenu(@PathVariable Long restaurantId,
                                                          @PathVariable Long menu_itemId,
                                                          @Valid @RequestBody MenuItemRequestDto menuItemRequestDto)
    {
        MenuItemResponceDto response=menuItemService.updateMenu(restaurantId,menu_itemId,menuItemRequestDto);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/restaurant/{restaurantId}/menu/{id}")
    public ResponseEntity<String>  deleteById(@PathVariable Long restaurantId, @PathVariable Long id)
    {
        menuItemService.deleteById(restaurantId,id);
        return ResponseEntity.ok("MenuItem deleted successfully");
    }


}
