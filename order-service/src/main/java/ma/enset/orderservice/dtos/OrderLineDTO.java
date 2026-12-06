package ma.enset.orderservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderLineDTO {
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount; // remise en pourcentage (ex: 10 = 10%)
}
