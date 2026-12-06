package com.hajar.inventory_service.query.handlers;

import lombok.AllArgsConstructor;
import com.hajar.inventory_service.events.CategoryCreatedEvent;
import com.hajar.inventory_service.events.CategoryUpdatedEvent;
import com.hajar.inventory_service.query.entities.Category;
import com.hajar.inventory_service.query.repository.CategoryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryEventHandler {
    private CategoryRepository categoryRepository;

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        Category category = new Category();
        category.setId(event.getCategoryId());
        category.setName(event.getName());
        category.setDescription(event.getDescription());
        categoryRepository.save(category);
    }

    @EventHandler
    public void on(CategoryUpdatedEvent event) {
        Category category = categoryRepository.findById(event.getCategoryId()).orElseThrow();
        category.setName(event.getName());
        category.setDescription(event.getDescription());
        categoryRepository.save(category);
    }
}
