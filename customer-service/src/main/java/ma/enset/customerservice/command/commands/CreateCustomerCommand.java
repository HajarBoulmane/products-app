package ma.enset.customerservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class CreateCustomerCommand {
    @TargetAggregateIdentifier
    private String customerId;
    private String name;
    private String address;
    private String email;
    private String phone;
}
