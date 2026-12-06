package com.hajar.inventory_service.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CategoryCreatedEvent {
    private String categoryId;
    private String name;
    private String description;
}
