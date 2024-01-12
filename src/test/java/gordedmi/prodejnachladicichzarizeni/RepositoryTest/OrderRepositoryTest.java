package gordedmi.prodejnachladicichzarizeni.RepositoryTest;

import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Enums.OrderStatus;
import gordedmi.prodejnachladicichzarizeni.Repository.CustomerRepository;
import gordedmi.prodejnachladicichzarizeni.Repository.OrderRepository;
import gordedmi.prodejnachladicichzarizeni.Repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;


    private Order testOrder;
    private Customer testCustomer;
    private Product testProduct;

    @BeforeEach
    void setup() {
        testCustomer = new Customer();
        testCustomer.setFirstName("John");
        testCustomer.setLastName("Doe");
        testCustomer.setAddress("123 Main St");
        testCustomer.setEmail("john.doe@example.com");
        testCustomer.setPhoneNumber("555-1234");
        testCustomer = customerRepository.save(testCustomer);

        testProduct = new Product();
        testProduct.setName("Test Product");
        testProduct.setDescription("A product description.");
        testProduct.setPrice(299.99);
        testProduct.setQuantityInStock(100);
        testProduct = productRepository.save(testProduct);

        testOrder = new Order();
        testOrder.setDate(new Date());
        testOrder.setTotalPrice(299.99);
        testOrder.setStatus(OrderStatus.NEW);
        testOrder.setCustomer(testCustomer);
        testOrder.setProducts(List.of(testProduct));
        testOrder.setAddress(testCustomer.getAddress());

        testOrder = orderRepository.save(testOrder);
    }

    @Test
    public void whenFindTopByCustomerIdOrderByIdDesc_thenGetLastOrder() {
        Optional<Order> foundOrder = orderRepository.findTopByCustomerIdOrderByIdDesc(testCustomer.getId());
        assertThat(foundOrder).isPresent();
        assertThat(foundOrder.get().getId()).isEqualTo(testOrder.getId());
    }

    @Test
    public void whenFindOrdersByCustomerId_thenGetOrdersList() {
        List<Order> foundOrders = orderRepository.findOrdersByCustomerId(testCustomer.getId());
        assertThat(foundOrders).isNotEmpty();
        assertThat(foundOrders.get(0).getId()).isEqualTo(testOrder.getId());
    }
}
