package guru.springframework.spring_7_rest_mvc.services;

import guru.springframework.spring_7_rest_mvc.model.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService {

    private HashMap<UUID, Customer> customers;

    public CustomerServiceImpl() {
        this.customers = new HashMap<>();

        Customer customer1 = Customer.builder()
                .id(UUID.randomUUID())
                .name("Customer 1")
                .version(1)
                .createdDate(LocalDateTime.now())
                .lastModifiedDate(LocalDateTime.now())
                .build();
        Customer customer2 = Customer.builder()
                .id(UUID.randomUUID())
                .name("Customer 1")
                .version(1)
                .createdDate(LocalDateTime.now())
                .lastModifiedDate(LocalDateTime.now())
                .build();
        Customer customer3 = Customer.builder()
                .id(UUID.randomUUID())
                .name("Customer 1")
                .version(1)
                .createdDate(LocalDateTime.now())
                .lastModifiedDate(LocalDateTime.now())
                .build();

        customers.put(customer1.getId(), customer1);
        customers.put(customer2.getId(), customer2);
        customers.put(customer3.getId(), customer3);

    }

    @Override
    public void patchCustomerById(UUID customerId, Customer customer) {
        Customer existing = customers.get(customerId);

        if (existing == null) {
            throw new IllegalArgumentException("Customer with id " + customerId + " does not exist");
        }

        if (StringUtils.hasText(customer.getName())) {
            existing.setName(customer.getName());
        }
        if (customer.getVersion() != 0) {
            existing.setVersion(customer.getVersion());
        }

        existing.setLastModifiedDate(customer.getLastModifiedDate());

        customers.put(customerId, existing);
    }

    @Override
    public void deleteById(UUID customerId) {
        Customer existing = customers.get(customerId);

        if (existing == null) {
            throw new IllegalArgumentException("Customer with id " + customerId + " does not exist");
        }

        customers.remove(customerId);
    }

    @Override
    public void updateCustomerById(UUID customerId, Customer customer) {

        Customer existing = customers.get(customerId);

        if (existing == null) {
            throw new IllegalArgumentException("Customer with id " + customerId + " does not exist");
        }

        existing.setName(customer.getName());
        existing.setVersion(customer.getVersion());
        existing.setLastModifiedDate(customer.getLastModifiedDate());

        customers.put(customerId, existing);
    }

    @Override
    public Customer saveCustomer(Customer customer) {
        Customer savedCustomer = Customer.builder()
                .id(UUID.randomUUID())
                .name(customer.getName())
                .version(customer.getVersion())
                .createdDate(LocalDateTime.now())
                .lastModifiedDate(LocalDateTime.now())
                .build();

        customers.put(savedCustomer.getId(), savedCustomer);

        return savedCustomer;
    }

    @Override
    public List<Customer> getCustomers() {
        return new ArrayList<>(customers.values());
    }

    @Override
    public Customer getCustomerById(UUID id) {
        return customers.get(id);
    }
}
