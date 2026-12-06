package com.hajar.inventory_service.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import com.hajar.inventory_service.enums.ProductState;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class CreateProductCommand {
    @TargetAggregateIdentifier
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private ProductState state;
    private String categoryId;
}
