package com.hajar.inventory_service.query.controllers;

import lombok.AllArgsConstructor;
import com.hajar.inventory_service.query.entities.Product;
import com.hajar.inventory_service.query.queries.GetAllProductsQuery;
import com.hajar.inventory_service.query.queries.GetProductByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/products")
@AllArgsConstructor
public class ProductQueryController {
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Product>> allProducts() {
        return queryGateway.query(new GetAllProductsQuery(),
                ResponseTypes.multipleInstancesOf(Product.class));
    }

    @GetMapping("/byId/{id}")
    public CompletableFuture<Product> productById(@PathVariable String id) {
        return queryGateway.query(new GetProductByIdQuery(id),
                ResponseTypes.instanceOf(Product.class));
    }
}
