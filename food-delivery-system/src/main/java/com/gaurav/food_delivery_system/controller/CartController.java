package com.gaurav.food_delivery_system.controller;

import com.gaurav.food_delivery_system.dto.request.CartRequestDto;
import com.gaurav.food_delivery_system.dto.responce.CartResponceDto;
import com.gaurav.food_delivery_system.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }


    // GET CART
    @GetMapping("/{userId}")
    public ResponseEntity<CartResponceDto> getCart(
            @PathVariable Long userId
    ) {

        return ResponseEntity.ok(
                cartService.getOrCreateCart(userId)
        );
    }


    // ADD ITEM TO CART
    @PostMapping("/{userId}/items")
    public ResponseEntity<CartResponceDto> addToCart(
            @PathVariable Long userId,
            @Valid @RequestBody CartRequestDto request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        cartService.addToCart(
                                userId,
                                request
                        )
                );
    }


    // UPDATE ITEM
    @PutMapping("/{userId}/items/{menuItemId}")
    public ResponseEntity<CartResponceDto> updateCartItem(
            @PathVariable Long userId,
            @PathVariable Long menuItemId,
            @RequestParam Integer quantity
    ) {

        return ResponseEntity.ok(
                cartService.updateCartItem(
                        userId,
                        menuItemId,
                        quantity
                )
        );
    }


    // REMOVE ITEM
    @DeleteMapping("/{userId}/items/{menuItemId}")
    public ResponseEntity<CartResponceDto> removeFromCart(
            @PathVariable Long userId,
            @PathVariable Long menuItemId
    ) {

        return ResponseEntity.ok(
                cartService.removeFromCart(
                        userId,
                        menuItemId
                )
        );
    }


    // CLEAR CART
    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<Void> clearCart(
            @PathVariable Long userId
    ) {

        cartService.clearCart(userId);

        return ResponseEntity.noContent().build();
    }
}