package com.hajar.inventory_service.query.repository;

import com.hajar.inventory_service.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
