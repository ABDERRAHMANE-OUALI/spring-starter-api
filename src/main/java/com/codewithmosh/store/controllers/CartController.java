package com.codewithmosh.store.controllers;

import com.codewithmosh.store.services.CartService;
import com.codewithmosh.store.dtos.*;
import com.codewithmosh.store.entities.Cart;
import com.codewithmosh.store.mappers.CartMapper;
import com.codewithmosh.store.repositories.CartRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@RequestMapping("/carts")
public class CartController {
    private final CartRepository cartRepository;
    private CartMapper cartMapper;
    private CartService cartService;

    @GetMapping
    public ResponseEntity<List<CartDto>> getCarts() {
        var carts = cartRepository.findAll().stream().map(cart -> cartMapper.toCartDto(cart)).toList();

        return ResponseEntity.ok(carts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartDto> getCart(@PathVariable UUID id) {
        var cart = cartRepository.findById(id).orElse(null);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cartMapper.toCartDto(cart));
    }

    @PostMapping
    public ResponseEntity<Cart> createCart(@RequestBody Cart cart, UriComponentsBuilder uriBuilder) {
        if (cart == null) {
            return ResponseEntity.badRequest().build();
        }

        var createdCart = cartRepository.save(cart);
        var uri = uriBuilder.path("/carts/{id}").buildAndExpand(createdCart.getId()).toUri();
        return ResponseEntity.created(uri).body(createdCart);
    }

    @PostMapping("/{cartId}/items")
    public ResponseEntity<CartItemDto> addToCart(@PathVariable UUID cartId, @Valid @RequestBody AddToCartRequest cartRequest) {
        var cartItemDto = cartService.addToCart(cartId, cartRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(cartItemDto);
    }

    @PutMapping("/{cartId}/items/{productId}")
    public ResponseEntity<?> updateCart(@PathVariable UUID cartId, @PathVariable Long productId,
                                        @Valid @RequestBody UpdateCartRequest updateCartRequest) {
        var cartItem = cartService.updateCart(cartId, productId, updateCartRequest);
        return ResponseEntity.ok(cartMapper.toCartItemDto(cartItem));
    }

    @DeleteMapping("/{cartId}/items/{productId}")
    public ResponseEntity<?> deleteFromCart(@PathVariable UUID cartId, @PathVariable Long productId) {
        cartService.deleteFromCart(cartId, productId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{cartId}/items")
    public ResponseEntity<Void> clearCart(@PathVariable UUID cartId) {
        cartService.clearCart(cartId);
        return ResponseEntity.noContent().build();
    }
}