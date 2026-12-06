package com.hajar.inventory_service.command.controllers;

import lombok.AllArgsConstructor;
import com.hajar.inventory_service.command.commands.CreateProductCommand;
import com.hajar.inventory_service.command.commands.UpdateProductCommand;
import com.hajar.inventory_service.command.dtos.CreateProductRequestDTO;
import com.hajar.inventory_service.command.dtos.UpdateProductRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/products")
@AllArgsConstructor
public class ProductCommandController {
    private CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createProduct(@RequestBody CreateProductRequestDTO request) {
        return commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.price(),
                request.quantity(),
                request.state(),
                request.categoryId()
        ));
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> updateProduct(@PathVariable String id,
                                                   @RequestBody UpdateProductRequestDTO request) {
        return commandGateway.send(new UpdateProductCommand(
                id,
                request.name(),
                request.price(),
                request.quantity(),
                request.state(),
                request.categoryId()
        ));
    }
}
