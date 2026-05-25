package org.example.b4.controller;

import lombok.RequiredArgsConstructor;
import org.example.b4.NotFoundException;
import org.example.b4.entity.Product;
import org.example.b4.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping
    public ResponseEntity<List<Product>> findAll()
    {
        return ResponseEntity.ok(productService.findAll());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable String id, @RequestBody Product product) {
        try {
            Product product1=productService.findById(id);
            product1.setName(product.getName());
            return ResponseEntity.ok(productService.save(product1));
        }catch (NotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        try {
            Product product1=productService.findById(id);
            productService.delete(id);
            return ResponseEntity.noContent().build();
        }catch (NotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }
}
