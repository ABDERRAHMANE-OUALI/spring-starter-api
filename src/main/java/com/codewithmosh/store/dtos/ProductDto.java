package com.codewithmosh.store.dtos;

import java.math.BigDecimal;
import java.util.Set;

public record ProductDto(Long id, String name, String description, BigDecimal price, Long categoryId) {
    static public Set<String> fields() {
        return Set.of("id", "name", "description", "price", "categoryId");
    }
}
