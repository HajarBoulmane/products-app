package ma.enset.orderservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ma.enset.orderservice.dtos.OrderLineDTO;
import ma.enset.orderservice.enums.OrderStatus;

import java.util.Date;
import java.util.List;

@Getter
@AllArgsConstructor
public class OrderCreatedEvent {
    private String orderId;
    private String customerId;
    private Date orderDate;
    private Date deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderLineDTO> lines;
    private double totalAmount;
}
