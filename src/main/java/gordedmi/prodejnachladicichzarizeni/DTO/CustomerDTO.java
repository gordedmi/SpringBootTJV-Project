package gordedmi.prodejnachladicichzarizeni.DTO;

import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String address;
    private String email;
    private String phoneNumber;
    private List<OrderDTO> orders;

    public CustomerDTO(Customer customer) {
        this.id = customer.getId();
        this.firstName = customer.getFirstName();
        this.lastName = customer.getLastName();
        this.address = customer.getAddress();
        this.email = customer.getEmail();
        this.phoneNumber = customer.getPhoneNumber();
        if (customer.getOrders() != null) {
            this.orders = customer.getOrders().stream()
                    .map(OrderDTO::new)
                    .collect(Collectors.toList());
        }
    }
}