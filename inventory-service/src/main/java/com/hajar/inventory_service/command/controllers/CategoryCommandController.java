package com.hajar.inventory_service.command.controllers;

import lombok.AllArgsConstructor;
import com.hajar.inventory_service.command.commands.CreateCategoryCommand;
import com.hajar.inventory_service.command.commands.UpdateCategoryCommand;
import com.hajar.inventory_service.command.dtos.CreateCategoryRequestDTO;
import com.hajar.inventory_service.command.dtos.UpdateCategoryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/categories")
@AllArgsConstructor
public class CategoryCommandController {
    private CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createCategory(@RequestBody CreateCategoryRequestDTO request) {
        return commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.description()
        ));
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> updateCategory(@PathVariable String id,
                                                    @RequestBody UpdateCategoryRequestDTO request) {
        return commandGateway.send(new UpdateCategoryCommand(
                id,
                request.name(),
                request.description()
        ));
    }
}
