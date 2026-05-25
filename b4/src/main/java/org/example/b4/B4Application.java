package org.example.b4;

import org.example.b4.entity.Product;
import org.example.b4.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class B4Application {

    public static void main(String[] args) {
        SpringApplication.run(B4Application.class, args);
    }
    @Bean
    CommandLineRunner init(ProductRepository productRepository) {
        return args -> {

            Product p1 = new Product(null, "Laptop Dell");
            Product p2 = new Product(null, "IPhone 15");
            Product p3 = new Product(null, "Samsung S24");
            Product p4 = new Product(null, "Tai nghe Sony");
            Product p5 = new Product(null, "Bàn phím cơ");

            productRepository.save(p1);
            productRepository.save(p2);
            productRepository.save(p3);
            productRepository.save(p4);
            productRepository.save(p5);
        };
    }

}
