package com.hajar.inventory_service.query.handlers;

import lombok.AllArgsConstructor;
import com.hajar.inventory_service.query.entities.Category;
import com.hajar.inventory_service.query.queries.GetAllCategoriesQuery;
import com.hajar.inventory_service.query.queries.GetCategoryByIdQuery;
import com.hajar.inventory_service.query.repository.CategoryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryQueryHandler {
    private CategoryRepository categoryRepository;

    @QueryHandler
    public List<Category> on(GetAllCategoriesQuery query) {
        return categoryRepository.findAll();
    }

    @QueryHandler
    public Category on(GetCategoryByIdQuery query) {
        return categoryRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }
}
