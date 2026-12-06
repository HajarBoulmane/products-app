package ma.enset.orderservice.query.handlers;

import lombok.AllArgsConstructor;
import ma.enset.orderservice.query.entities.Order;
import ma.enset.orderservice.query.queries.GetAllOrdersQuery;
import ma.enset.orderservice.query.queries.GetOrderByIdQuery;
import ma.enset.orderservice.query.queries.GetOrdersByCustomerIdQuery;
import ma.enset.orderservice.query.repository.OrderRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OrderQueryHandler {
    private OrderRepository orderRepository;

    @QueryHandler
    public List<Order> on(GetAllOrdersQuery query) {
        return orderRepository.findAll();
    }

    @QueryHandler
    public Order on(GetOrderByIdQuery query) {
        return orderRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @QueryHandler
    public List<Order> on(GetOrdersByCustomerIdQuery query) {
        return orderRepository.findByCustomerId(query.getCustomerId());
    }
}
