package ma.enset.orderservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ma.enset.orderservice.dtos.OrderLineDTO;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.Date;
import java.util.List;

@Getter
@AllArgsConstructor
public class CreateOrderCommand {
    @TargetAggregateIdentifier
    private String orderId;
    private String customerId;
    private Date orderDate;
    private Date deliveryDate;
    private String deliveryAddress;
    private List<OrderLineDTO> lines;
}
