package com.codewithmosh.store.dtos;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Data
public class CartDto {
    private UUID id;

    private LocalDate dateCreated;

    private List<CartItemDto> cartItems;
}
