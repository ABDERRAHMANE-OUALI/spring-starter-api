package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dtos.ProductDto;
import com.codewithmosh.store.mappers.ProductsMapper;
import com.codewithmosh.store.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {
    private final ProductRepository productRepository;
    private ProductsMapper productMapper;

    @GetMapping
    public ResponseEntity<List<ProductDto>> getProducts(@RequestParam(required = false, defaultValue = "name", name = "sort") String sort) {
        Set<String> sortKeys = ProductDto.fields();
        if (!sortKeys.contains(sort)) {
            return ResponseEntity.badRequest().build();
        }
        var sortObj = Sort.by(sort);
        var products = productRepository.findAll(sortObj).stream().map(productMapper::toDto).toList();
        return  ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable long id) {
        var product = productRepository.findById(id).map(productMapper::toDto).orElse(null);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }
}
