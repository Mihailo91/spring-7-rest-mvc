package guru.springframework.spring_7_rest_mvc.services;

import guru.springframework.spring_7_rest_mvc.model.CustomerDTO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class CustomerServiceImpl implements CustomerService {

    private HashMap<UUID, CustomerDTO> customers;

    public CustomerServiceImpl() {
        this.customers = new HashMap<>();

        CustomerDTO customer1 = CustomerDTO.builder()
                .id(UUID.randomUUID())
                .name("Customer 1")
                .version(1)
                .createdDate(LocalDateTime.now())
                .lastModifiedDate(LocalDateTime.now())
                .build();
        CustomerDTO customer2 = CustomerDTO.builder()
                .id(UUID.randomUUID())
                .name("Customer 1")
                .version(1)
                .createdDate(LocalDateTime.now())
                .lastModifiedDate(LocalDateTime.now())
                .build();
        CustomerDTO customer3 = CustomerDTO.builder()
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
    public void patchCustomerById(UUID customerId, CustomerDTO customer) {
        CustomerDTO existing = customers.get(customerId);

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
    public boolean deleteById(UUID customerId) {
        CustomerDTO existing = customers.get(customerId);

        if (existing == null) {
            throw new IllegalArgumentException("Customer with id " + customerId + " does not exist");
        }

        customers.remove(customerId);

        return true;
    }

    @Override
    public Optional<CustomerDTO> updateCustomerById(UUID customerId, CustomerDTO customer) {

        CustomerDTO existing = customers.get(customerId);

        if (existing == null) {
            throw new IllegalArgumentException("Customer with id " + customerId + " does not exist");
        }

        existing.setName(customer.getName());
        existing.setVersion(customer.getVersion());
        existing.setLastModifiedDate(customer.getLastModifiedDate());

        customers.put(customerId, existing);

        return Optional.of(existing);
    }

    @Override
    public CustomerDTO saveCustomer(CustomerDTO customer) {
        CustomerDTO savedCustomer = CustomerDTO.builder()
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
    public List<CustomerDTO> getCustomers() {
        return new ArrayList<>(customers.values());
    }

    @Override
    public Optional<CustomerDTO> getCustomerById(UUID id) {
        return Optional.of(customers.get(id));
    }
}
