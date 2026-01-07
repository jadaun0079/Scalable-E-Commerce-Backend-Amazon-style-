package com.ecommerce.backend;

import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository productRepo) {
        return args -> {
            Product p = new Product();
            p.setName("Laptop");
            p.setDescription("Gaming Laptop");
            p.setPrice(1200);
            p.setStock(10);

            productRepo.save(p);
        };
    }
}
