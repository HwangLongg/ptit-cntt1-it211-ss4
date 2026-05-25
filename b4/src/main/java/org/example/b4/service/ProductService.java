package org.example.b4.service;

import lombok.RequiredArgsConstructor;
import org.example.b4.NotFoundException;
import org.example.b4.entity.Product;
import org.example.b4.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    public Product findById(String id) {
        return productRepository.findById(id).orElseThrow(()->new NotFoundException("Product not found"));
    }
    public Product save(Product product) {
        return productRepository.save(product);
    }
    public void delete(String id) {
        productRepository.deleteById(id);
    }
}
