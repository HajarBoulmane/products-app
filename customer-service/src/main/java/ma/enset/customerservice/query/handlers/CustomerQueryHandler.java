package ma.enset.customerservice.query.handlers;

import lombok.AllArgsConstructor;
import ma.enset.customerservice.query.entities.Customer;
import ma.enset.customerservice.query.queries.GetAllCustomersQuery;
import ma.enset.customerservice.query.queries.GetCustomerByIdQuery;
import ma.enset.customerservice.query.repository.CustomerRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerQueryHandler {
    private CustomerRepository customerRepository;

    @QueryHandler
    public List<Customer> on(GetAllCustomersQuery query) {
        return customerRepository.findAll();
    }

    @QueryHandler
    public Customer on(GetCustomerByIdQuery query) {
        return customerRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }
}
