package ma.enset.orderservice.command.dtos;

import ma.enset.orderservice.enums.OrderStatus;

public record UpdateOrderStatusRequestDTO(OrderStatus status) {
}
