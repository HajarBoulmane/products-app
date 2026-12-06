package ma.enset.orderservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ma.enset.orderservice.enums.OrderStatus;

@Getter
@AllArgsConstructor
public class OrderStatusUpdatedEvent {
    private String orderId;
    private OrderStatus status;
}
