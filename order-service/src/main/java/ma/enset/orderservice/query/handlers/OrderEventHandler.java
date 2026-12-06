package ma.enset.orderservice.query.handlers;

import lombok.AllArgsConstructor;
import ma.enset.orderservice.dtos.OrderEventDTO;
import ma.enset.orderservice.events.OrderCreatedEvent;
import ma.enset.orderservice.events.OrderStatusUpdatedEvent;
import ma.enset.orderservice.query.entities.Order;
import ma.enset.orderservice.query.entities.OrderLine;
import ma.enset.orderservice.query.repository.OrderRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderEventHandler {
    private OrderRepository orderRepository;
    private StreamBridge streamBridge;

    @EventHandler
    public void on(OrderCreatedEvent event) {
        List<OrderLine> lines = event.getLines().stream()
                .map(l -> new OrderLine(
                        UUID.randomUUID().toString(),
                        l.getProductId(),
                        l.getQuantity(),
                        l.getUnitPrice(),
                        l.getDiscount()))
                .collect(Collectors.toList());
        Order order = new Order();
        order.setId(event.getOrderId());
        order.setCustomerId(event.getCustomerId());
        order.setOrderDate(event.getOrderDate());
        order.setDeliveryDate(event.getDeliveryDate());
        order.setDeliveryAddress(event.getDeliveryAddress());
        order.setStatus(event.getStatus());
        order.setTotalAmount(event.getTotalAmount());
        order.setLines(lines);
        orderRepository.save(order);

        streamBridge.send("orders-out", new OrderEventDTO(
                event.getOrderId(),
                event.getCustomerId(),
                event.getTotalAmount()
        ));
    }

    @EventHandler
    public void on(OrderStatusUpdatedEvent event) {
        Order order = orderRepository.findById(event.getOrderId()).orElseThrow();
        order.setStatus(event.getStatus());
        orderRepository.save(order);
    }
}
