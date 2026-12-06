package com.hajar.inventory_service.query.controllers;

import lombok.AllArgsConstructor;
import com.hajar.inventory_service.query.entities.Category;
import com.hajar.inventory_service.query.queries.GetAllCategoriesQuery;
import com.hajar.inventory_service.query.queries.GetCategoryByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/categories")
@AllArgsConstructor
public class CategoryQueryController {
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Category>> allCategories() {
        return queryGateway.query(new GetAllCategoriesQuery(),
                ResponseTypes.multipleInstancesOf(Category.class));
    }

    @GetMapping("/byId/{id}")
    public CompletableFuture<Category> categoryById(@PathVariable String id) {
        return queryGateway.query(new GetCategoryByIdQuery(id),
                ResponseTypes.instanceOf(Category.class));
    }
}
