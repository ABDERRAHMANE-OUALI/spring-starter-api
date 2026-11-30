package com.codewithmosh.store.entities;

import com.codewithmosh.store.dtos.CartItemDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cart")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "date_created")
    private LocalDate dateCreated;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.MERGE, orphanRemoval = true)
    private List<CartItem> cartItems;


    public CartItem getCartItemByProductId(Long productId) {
        return cartItems.stream().filter(cartItem -> cartItem.getProduct().getId().equals(productId)).findFirst().orElse(null);
    }

    public void addProduct(Product product) {
        var cartItem = getCartItemByProductId(product.getId());
        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        } else {
            var createdCartItem = new CartItem();
            createdCartItem.setProduct(product);
            createdCartItem.setQuantity(1);
            createdCartItem.setCart(this);
            getCartItems().add(cartItem);
        }
    }

    public void removeProduct(Long productId) {
        var cartItem = getCartItemByProductId(productId);
        getCartItems().remove(cartItem);
        cartItem.setCart(null);
    }
}