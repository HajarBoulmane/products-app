package ma.enset.customerservice.query.handlers;

import lombok.AllArgsConstructor;
import ma.enset.customerservice.events.CustomerCreatedEvent;
import ma.enset.customerservice.events.CustomerUpdatedEvent;
import ma.enset.customerservice.query.entities.Customer;
import ma.enset.customerservice.query.repository.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerEventHandler {
    private CustomerRepository customerRepository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        Customer customer = new Customer();
        customer.setId(event.getCustomerId());
        customer.setName(event.getName());
        customer.setAddress(event.getAddress());
        customer.setEmail(event.getEmail());
        customer.setPhone(event.getPhone());
        customerRepository.save(customer);
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {
        Customer customer = customerRepository.findById(event.getCustomerId()).orElseThrow();
        customer.setName(event.getName());
        customer.setAddress(event.getAddress());
        customer.setEmail(event.getEmail());
        customer.setPhone(event.getPhone());
        customerRepository.save(customer);
    }
}
