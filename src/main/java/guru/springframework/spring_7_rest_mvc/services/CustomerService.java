package guru.springframework.spring_7_rest_mvc.services;

import guru.springframework.spring_7_rest_mvc.model.Customer;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerService {
    void patchCustomerById(UUID customerId, Customer customer);
    void deleteById(UUID customerId);
    void updateCustomerById(UUID customerId, Customer customer);
    Customer saveCustomer(Customer customer);
    List<Customer> getCustomers();
    Optional<Customer> getCustomerById(UUID id);
}
