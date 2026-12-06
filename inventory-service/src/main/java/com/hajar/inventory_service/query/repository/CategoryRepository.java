package com.hajar.inventory_service.query.repository;

import com.hajar.inventory_service.query.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
}
