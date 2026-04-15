package guru.springframework.spring_7_rest_mvc.services;

import guru.springframework.spring_7_rest_mvc.model.CustomerDTO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerService {
    void patchCustomerById(UUID customerId, CustomerDTO customer);
    boolean deleteById(UUID customerId);
    Optional<CustomerDTO> updateCustomerById(UUID customerId, CustomerDTO customer);
    CustomerDTO saveCustomer(CustomerDTO customer);
    List<CustomerDTO> getCustomers();
    Optional<CustomerDTO> getCustomerById(UUID id);
}
