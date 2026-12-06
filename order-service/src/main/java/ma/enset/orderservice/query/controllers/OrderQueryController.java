package ma.enset.orderservice.query.controllers;

import lombok.AllArgsConstructor;
import ma.enset.orderservice.query.entities.Order;
import ma.enset.orderservice.query.queries.GetAllOrdersQuery;
import ma.enset.orderservice.query.queries.GetOrderByIdQuery;
import ma.enset.orderservice.query.queries.GetOrdersByCustomerIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/orders")
@AllArgsConstructor
public class OrderQueryController {
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Order>> allOrders() {
        return queryGateway.query(new GetAllOrdersQuery(),
                ResponseTypes.multipleInstancesOf(Order.class));
    }

    @GetMapping("/byId/{id}")
    public CompletableFuture<Order> orderById(@PathVariable String id) {
        return queryGateway.query(new GetOrderByIdQuery(id),
                ResponseTypes.instanceOf(Order.class));
    }

    @GetMapping("/byCustomer/{customerId}")
    public CompletableFuture<List<Order>> ordersByCustomer(@PathVariable String customerId) {
        return queryGateway.query(new GetOrdersByCustomerIdQuery(customerId),
                ResponseTypes.multipleInstancesOf(Order.class));
    }
}
