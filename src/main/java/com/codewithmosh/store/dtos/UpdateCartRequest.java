package com.codewithmosh.store.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateCartRequest {
    @NotNull
    @Min(value = 1, message = "quantity must not be less then 1")
    private Integer quantity;
}
