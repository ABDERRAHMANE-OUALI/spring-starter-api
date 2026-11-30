package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dtos.ProductDto;
import com.codewithmosh.store.dtos.ProductRequest;
import com.codewithmosh.store.entities.Category;
import com.codewithmosh.store.entities.Product;
import com.codewithmosh.store.mappers.ProductsMapper;
import com.codewithmosh.store.repositories.CategoryRepository;
import com.codewithmosh.store.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private ProductsMapper productMapper;

    @GetMapping
    public ResponseEntity<List<ProductDto>> getProducts(@RequestParam(required = false, name = "categoryId") Byte categoryId) {
        if (categoryId == null) {
            return ResponseEntity.badRequest().build();
        }
        var products = productRepository.findAllByCategoryId(categoryId).stream().map(productMapper::toDto).toList();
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

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductRequest productRequest,
            UriComponentsBuilder uriBuilder) {
        if (productRequest == null) {
            return ResponseEntity.badRequest().build();
        }
        var product = productMapper.toEntity(productRequest);
        var createdProduct = productRepository.save(product);
        var uri = uriBuilder.path("/products/{id}").buildAndExpand(createdProduct.getId()).toUri();

        return ResponseEntity.created(uri).body(productMapper.toDto(createdProduct));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable long id,
            @RequestBody ProductRequest productRequest) {
        var product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        if (productRequest == null) {
            return ResponseEntity.badRequest().build();
        }

        productMapper.updateEntity(productRequest, product);
        var updatedProduct = productRepository.save(product);

        return ResponseEntity.ok(productMapper.toDto(updatedProduct));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable long id) {
        var product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        productRepository.delete(product);
        return ResponseEntity.noContent().build();
    }

}
