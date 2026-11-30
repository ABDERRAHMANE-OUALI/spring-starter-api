package com.codewithmosh.store.dtos;

import java.math.BigDecimal;

public record ProductRequest(String name, String description, BigDecimal price, Byte categoryId) {
}