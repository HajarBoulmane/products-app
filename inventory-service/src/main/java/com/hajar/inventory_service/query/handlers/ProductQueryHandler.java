package com.hajar.inventory_service.query.handlers;

import lombok.AllArgsConstructor;
import com.hajar.inventory_service.query.entities.Product;
import com.hajar.inventory_service.query.queries.GetAllProductsQuery;
import com.hajar.inventory_service.query.queries.GetProductByIdQuery;
import com.hajar.inventory_service.query.repository.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductQueryHandler {
    private ProductRepository productRepository;

    @QueryHandler
    public List<Product> on(GetAllProductsQuery query) {
        return productRepository.findAll();
    }

    @QueryHandler
    public Product on(GetProductByIdQuery query) {
        return productRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
}
