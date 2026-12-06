package com.hajar.inventory_service.query.handlers;

import lombok.AllArgsConstructor;
import com.hajar.inventory_service.events.ProductCreatedEvent;
import com.hajar.inventory_service.events.ProductUpdatedEvent;
import com.hajar.inventory_service.query.entities.Category;
import com.hajar.inventory_service.query.entities.Product;
import com.hajar.inventory_service.query.repository.CategoryRepository;
import com.hajar.inventory_service.query.repository.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProductEventHandler {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    @EventHandler
    public void on(ProductCreatedEvent event) {
        Category category = categoryRepository.findById(event.getCategoryId()).orElseThrow();
        Product product = new Product();
        product.setId(event.getProductId());
        product.setName(event.getName());
        product.setPrice(event.getPrice());
        product.setQuantity(event.getQuantity());
        product.setState(event.getState());
        product.setCategory(category);
        productRepository.save(product);
    }

    @EventHandler
    public void on(ProductUpdatedEvent event) {
        Product product = productRepository.findById(event.getProductId()).orElseThrow();
        Category category = categoryRepository.findById(event.getCategoryId()).orElseThrow();
        product.setName(event.getName());
        product.setPrice(event.getPrice());
        product.setQuantity(event.getQuantity());
        product.setState(event.getState());
        product.setCategory(category);
        productRepository.save(product);
    }
}
