package gordedmi.prodejnachladicichzarizeni.DTO;


import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {

    private Long id;

    private Double totalPrice;

    private Date date;

    private OrderStatus status;

    private List<Product> products;

    private Customer customer;

    private String address;

    public OrderDTO(Order order) {
        this.id = order.getId();
        this.totalPrice = order.getTotalPrice();
        this.date = order.getDate();
        this.status = order.getStatus();
        this.products = order.getProducts();
        this.customer = order.getCustomer();
        this.address = order.getAddress();
    }
}
