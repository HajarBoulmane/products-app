package com.hajar.inventory_service.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import com.hajar.inventory_service.enums.ProductState;

@Getter
@AllArgsConstructor
public class ProductUpdatedEvent {
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private ProductState state;
    private String categoryId;
}
