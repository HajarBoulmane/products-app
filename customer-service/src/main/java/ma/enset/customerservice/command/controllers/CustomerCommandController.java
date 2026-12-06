package ma.enset.customerservice.command.controllers;

import lombok.AllArgsConstructor;
import ma.enset.customerservice.command.commands.CreateCustomerCommand;
import ma.enset.customerservice.command.commands.UpdateCustomerCommand;
import ma.enset.customerservice.command.dtos.CreateCustomerRequestDTO;
import ma.enset.customerservice.command.dtos.UpdateCustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customers")
@AllArgsConstructor
public class CustomerCommandController {
    private CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createCustomer(@RequestBody CreateCustomerRequestDTO request) {
        return commandGateway.send(new CreateCustomerCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        ));
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> updateCustomer(@PathVariable String id,
                                                    @RequestBody UpdateCustomerRequestDTO request) {
        return commandGateway.send(new UpdateCustomerCommand(
                id,
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        ));
    }
}
