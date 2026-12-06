package com.hajar.inventory_service.command.dtos;

import com.hajar.inventory_service.enums.ProductState;

public record UpdateProductRequestDTO(String name, double price, int quantity, ProductState state, String categoryId) {
}
