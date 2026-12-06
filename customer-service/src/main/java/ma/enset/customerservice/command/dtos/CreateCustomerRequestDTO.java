package ma.enset.customerservice.command.dtos;

public record CreateCustomerRequestDTO(String name, String address, String email, String phone) {
}
