package com.re.ex3.controller;

import com.re.ex3.entity.Product;
import com.re.ex3.entity.request.ProductRequestDto;
import com.re.ex3.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    @GetMapping("")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductDetail(@PathVariable Long id) {
        Product detail = service.getProductDetail(id);
        if (detail == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(detail);
    }

    @PostMapping("")
    public ResponseEntity<?> createProduct(@RequestBody ProductRequestDto request) {
        if (request.getName() == null || request.getName().isEmpty() || request.getPrice() == null || request.getPrice() <= 0) {
            return ResponseEntity.badRequest().body("Name and price are required");
        }

        Product saved = service.saveProduct(Product.builder()
                .name(request.getName())
                .price(request.getPrice())
                .build());

        URI location = URI.create("/products/" + saved.getId());
        return ResponseEntity.created(location).body(saved);
    }
}
