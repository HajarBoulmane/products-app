package ma.enset.orderservice.command.controllers;

import lombok.AllArgsConstructor;
import ma.enset.orderservice.command.commands.CreateOrderCommand;
import ma.enset.orderservice.command.commands.UpdateOrderStatusCommand;
import ma.enset.orderservice.command.dtos.CreateOrderRequestDTO;
import ma.enset.orderservice.command.dtos.UpdateOrderStatusRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/orders")
@AllArgsConstructor
public class OrderCommandController {
    private CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createOrder(@RequestBody CreateOrderRequestDTO request) {
        return commandGateway.send(new CreateOrderCommand(
                UUID.randomUUID().toString(),
                request.customerId(),
                new Date(),
                request.deliveryDate(),
                request.deliveryAddress(),
                request.lines()
        ));
    }

    @PutMapping("/updateStatus/{id}")
    public CompletableFuture<String> updateStatus(@PathVariable String id,
                                                  @RequestBody UpdateOrderStatusRequestDTO request) {
        return commandGateway.send(new UpdateOrderStatusCommand(
                id,
                request.status()
        ));
    }
}
