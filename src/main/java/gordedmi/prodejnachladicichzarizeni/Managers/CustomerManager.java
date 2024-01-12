package gordedmi.prodejnachladicichzarizeni.Managers;

import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Service.CustomerService;
import gordedmi.prodejnachladicichzarizeni.Service.OrderService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerManager {

    private final CustomerService customerService;
    private final OrderService orderService;

    public void deleteCustomerById(Long id) {
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            throw new EntityNotFoundException("Customer with ID " + id + " not found.");
        }
        orderService.deleteOrdersByCustomer(customer);
        customerService.deleteCustomerById(id);
    }
}
