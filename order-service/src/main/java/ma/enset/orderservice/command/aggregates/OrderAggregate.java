package ma.enset.orderservice.command.aggregates;

import ma.enset.orderservice.command.commands.CreateOrderCommand;
import ma.enset.orderservice.command.commands.UpdateOrderStatusCommand;
import ma.enset.orderservice.enums.OrderStatus;
import ma.enset.orderservice.events.OrderCreatedEvent;
import ma.enset.orderservice.events.OrderStatusUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class OrderAggregate {
    @AggregateIdentifier
    private String orderId;
    private String customerId;
    private OrderStatus status;
    private double totalAmount;

    public OrderAggregate() {
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        double totalAmount = command.getLines().stream()
                .mapToDouble(l -> l.getQuantity() * l.getUnitPrice() * (1 - l.getDiscount() / 100))
                .sum();
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getOrderId(),
                command.getCustomerId(),
                command.getOrderDate(),
                command.getDeliveryDate(),
                command.getDeliveryAddress(),
                OrderStatus.CREE,
                command.getLines(),
                totalAmount
        ));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.orderId = event.getOrderId();
        this.customerId = event.getCustomerId();
        this.status = event.getStatus();
        this.totalAmount = event.getTotalAmount();
    }

    @CommandHandler
    public void handle(UpdateOrderStatusCommand command) {
        AggregateLifecycle.apply(new OrderStatusUpdatedEvent(
                command.getOrderId(),
                command.getStatus()
        ));
    }

    @EventSourcingHandler
    public void on(OrderStatusUpdatedEvent event) {
        this.status = event.getStatus();
    }
}
