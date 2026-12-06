package ma.enset.orderservice.command.dtos;

import ma.enset.orderservice.dtos.OrderLineDTO;

import java.util.Date;
import java.util.List;

public record CreateOrderRequestDTO(String customerId, Date deliveryDate, String deliveryAddress, List<OrderLineDTO> lines) {
}
