package com.gaurav.food_delivery_system.service;

import com.gaurav.food_delivery_system.dto.request.CartRequestDto;
import com.gaurav.food_delivery_system.dto.responce.CartItemResponceDto;
import com.gaurav.food_delivery_system.dto.responce.CartResponceDto;
import com.gaurav.food_delivery_system.entity.Cart;
import com.gaurav.food_delivery_system.entity.CartItem;
import com.gaurav.food_delivery_system.entity.MenuItem;
import com.gaurav.food_delivery_system.entity.User;
import com.gaurav.food_delivery_system.exception.ResourceNotFoundException;
import com.gaurav.food_delivery_system.repository.CartItemRepository;
import com.gaurav.food_delivery_system.repository.CartRepository;
import com.gaurav.food_delivery_system.repository.MenuItemRepository;
import com.gaurav.food_delivery_system.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final MenuItemRepository menuItemRepository;

    public CartService(
            CartRepository cartRepository,
            CartItemRepository cartItemRepository,
            UserRepository userRepository,
            MenuItemRepository menuItemRepository
    ) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.menuItemRepository = menuItemRepository;
    }


    // ================= GET CART =================

    @Transactional
    public CartResponceDto getOrCreateCart(Long userId) {

        User user = userRepository.findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Cart cart = cartRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .orElseGet(() -> {

                    Cart newCart = new Cart();

                    newCart.setUser(user);
                    newCart.setTotalAmount(0);

                    return cartRepository.save(newCart);
                });

        return mapToResponseDTO(cart);
    }


    // ================= ADD TO CART =================

    @Transactional
    public CartResponceDto addToCart(
            Long userId,
            CartRequestDto request
    ) {

        User user = userRepository.findByIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        MenuItem menuItem = menuItemRepository
                .findByIdAndIsDeletedFalse(request.getMenuItemId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));


        if (!Boolean.TRUE.equals(menuItem.getAvailable())) {
            throw new IllegalArgumentException(
                    "Menu item is not available"
            );
        }


        if (request.getQuantity() == null ||
                request.getQuantity() <= 0) {

            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }


        Cart cart = cartRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .orElseGet(() -> {

                    Cart newCart = new Cart();

                    newCart.setUser(user);
                    newCart.setTotalAmount(0);

                    return cartRepository.save(newCart);
                });


        CartItem cartItem = cartItemRepository
                .findByCartIdAndMenuItemIdAndIsDeletedFalse(
                        cart.getId(),
                        request.getMenuItemId()
                )
                .orElse(null);


        if (cartItem != null) {

            cartItem.setQuantity(
                    cartItem.getQuantity() + request.getQuantity()
            );

            cartItem.setTotalPrice(
                    cartItem.getQuantity() * cartItem.getPrice()
            );

            cartItemRepository.save(cartItem);

        } else {

            cartItem = new CartItem();

            cartItem.setCart(cart);
            cartItem.setMenuItem(menuItem);

            cartItem.setQuantity(request.getQuantity());

            cartItem.setPrice(menuItem.getPrice());

            cartItem.setTotalPrice(
                    request.getQuantity() * menuItem.getPrice()
            );

            cartItemRepository.save(cartItem);

            cart.getCartItems().add(cartItem);
        }


        calculateTotal(cart);

        return mapToResponseDTO(cart);
    }


    // ================= UPDATE CART ITEM =================

    @Transactional
    public CartResponceDto updateCartItem(
            Long userId,
            Long menuItemId,
            Integer quantity
    ) {

        if (quantity == null || quantity <= 0) {

            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }


        Cart cart = cartRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart not found"));


        CartItem cartItem = cartItemRepository
                .findByCartIdAndMenuItemIdAndIsDeletedFalse(
                        cart.getId(),
                        menuItemId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cart item not found"
                        ));


        cartItem.setQuantity(quantity);

        cartItem.setTotalPrice(
                quantity * cartItem.getPrice()
        );

        cartItemRepository.save(cartItem);

        calculateTotal(cart);

        return mapToResponseDTO(cart);
    }


    // ================= REMOVE ITEM =================

    @Transactional
    public CartResponceDto removeFromCart(
            Long userId,
            Long menuItemId
    ) {

        Cart cart = cartRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart not found"));


        CartItem cartItem = cartItemRepository
                .findByCartIdAndMenuItemIdAndIsDeletedFalse(
                        cart.getId(),
                        menuItemId
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cart item not found"
                        ));


        cartItem.setIsDeleted(true);

        cartItemRepository.save(cartItem);

        calculateTotal(cart);

        return mapToResponseDTO(cart);
    }


    // ================= CLEAR CART =================

    @Transactional
    public void clearCart(Long userId) {

        Cart cart = cartRepository
                .findByUserIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart not found"));


        for (CartItem item : cart.getCartItems()) {

            item.setIsDeleted(true);

            cartItemRepository.save(item);
        }


        cart.setTotalAmount(0);

        cartRepository.save(cart);
    }


    // ================= CALCULATE TOTAL =================

    private void calculateTotal(Cart cart) {

        double total = cart.getCartItems()
                .stream()
                .filter(item ->
                        !Boolean.TRUE.equals(item.getIsDeleted()))
                .mapToDouble(CartItem::getTotalPrice)
                .sum();


        cart.setTotalAmount((int) total);

        cartRepository.save(cart);
    }


    // ================= ENTITY TO RESPONSE =================

    private CartResponceDto mapToResponseDTO(Cart cart) {

        CartResponceDto response = new CartResponceDto();

        response.setId(cart.getId());

        response.setCartItems(
                cart.getCartItems()
                        .stream()
                        .filter(item ->
                                !Boolean.TRUE.equals(
                                        item.getIsDeleted()))
                        .map(this::mapCartItemToResponseDTO)
                        .toList()
        );

        response.setTotalAmount(
                cart.getTotalAmount() == null
                        ? 0.0
                        : cart.getTotalAmount().doubleValue()
        );

        return response;
    }


    private CartItemResponceDto mapCartItemToResponseDTO(
            CartItem cartItem
    ) {

        CartItemResponceDto response =
                new CartItemResponceDto();

        response.setId(cartItem.getId());

        response.setMenuItemId(
                cartItem.getMenuItem().getId()
        );

        response.setQuantity(
                cartItem.getQuantity()
        );

        response.setPrice(
                cartItem.getPrice()
        );

        response.setTotalPrice(
                cartItem.getTotalPrice()
        );

        return response;
    }
}