package com.codewithmosh.store.services;

import com.codewithmosh.store.dtos.AddToCartRequest;
import com.codewithmosh.store.dtos.CartItemDto;
import com.codewithmosh.store.dtos.UpdateCartRequest;
import com.codewithmosh.store.entities.CartItem;
import com.codewithmosh.store.exceptions.CartNotFoundException;
import com.codewithmosh.store.exceptions.ProductNotFoundException;
import com.codewithmosh.store.mappers.CartMapper;
import com.codewithmosh.store.repositories.CartRepository;
import com.codewithmosh.store.repositories.ProductRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

@Service
@AllArgsConstructor
public class CartService {
    private CartRepository cartRepository;
    private ProductRepository productRepository;
    private CartMapper cartMapper;


    public CartItemDto addToCart(@PathVariable UUID cartId, @Valid @RequestBody AddToCartRequest cartRequest) {
        var product = productRepository.findById(cartRequest.getProductId()).orElse(null);
        if (product == null) {
            throw new ProductNotFoundException();
        }
        var cart = cartRepository.findById(cartId).orElse(null);
        if (cart == null) {
            throw new CartNotFoundException();
        }
        var searchedCartItem = cart.getCartItemByProductId(cartRequest.getProductId());
        cart.addProduct(product);
        cartRepository.save(cart);
        return cartMapper.toCartItemDto(searchedCartItem);
    }

    public CartItem updateCart(UUID cartId, Long productId,
                               UpdateCartRequest updateCartRequest) {
        var cart = cartRepository.findById(cartId).orElse(null);
        if (cart == null) {
            throw new CartNotFoundException();
        }
        var cartItem = cart.getCartItemByProductId(productId);
        if (cartItem == null) {
            throw new ProductNotFoundException();
        }
        cartItem.setQuantity(updateCartRequest.getQuantity());
        cartRepository.save(cart);
        return cartItem;
    }

    public void deleteFromCart(UUID cartId, Long productId) {
        var cart = cartRepository.findById(cartId).orElse(null);
        if (cart == null) {
            throw new CartNotFoundException();
        }
        var cartItem = cart.getCartItemByProductId(productId);
        if (cartItem == null) {
            throw new ProductNotFoundException();
        }
        cart.removeProduct(productId);
        cartRepository.save(cart);
    }

    public void clearCart(UUID cartId) {
        var cart = cartRepository.findById(cartId).orElse(null);
        if (cart == null) {
            throw new CartNotFoundException();
        }
        cart.getCartItems().clear();
        cartRepository.save(cart);
    }
}
