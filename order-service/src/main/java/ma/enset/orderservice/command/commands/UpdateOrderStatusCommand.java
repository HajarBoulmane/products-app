package ma.enset.orderservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ma.enset.orderservice.enums.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class UpdateOrderStatusCommand {
    @TargetAggregateIdentifier
    private String orderId;
    private OrderStatus status;
}
