package ma.enset.orderservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetOrdersByCustomerIdQuery {
    private String customerId;
}
