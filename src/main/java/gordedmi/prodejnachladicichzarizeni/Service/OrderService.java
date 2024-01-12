// OrderService с логированием
package gordedmi.prodejnachladicichzarizeni.Service;

import gordedmi.prodejnachladicichzarizeni.DTO.OrderDTO;
import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Repository.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository orderRepository;

    public List<Order> getAllOrders() {
        log.info("Fetching all orders");
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        log.info("Fetching order by id: {}", id);
        return orderRepository.findById(id).orElse(null);
    }

    public Order createOrder(Order order) {
        log.info("Creating new order: {}", order);
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        log.info("Deleting order with id: {}", id);
        if (!orderRepository.existsById(id)) {
            throw new EntityNotFoundException("Order with ID " + id + " not found.");
        }
        orderRepository.deleteById(id);
    }

    public Order getLastOrderByCustomerId(Long customerId) {
        log.info("Fetching last order for customer id: {}", customerId);
        return orderRepository.findTopByCustomerIdOrderByIdDesc(customerId).orElse(null);
    }

    public void updateOrder(Order order) {
        log.info("Updating order: {}", order);
        orderRepository.save(order);
    }

    public void deleteOrdersByCustomer(Customer customer) {
        log.info("Deleting orders for customer {}", customer.getId());
        List<Order> orders = orderRepository.findOrdersByCustomerId(customer.getId());
        for (Order order : orders) {
            order.setProducts(null);
            updateOrder(order);
            orderRepository.delete(order);
        }
    }

    public List<OrderDTO> getOrdersDTOByProductId(Long productId) {
        log.info("Fetching orders by product id: {}", productId);
        List<Order> orders = getAllOrders();
        return orders.stream()
                .filter(order -> order.getProducts().stream().anyMatch(product -> product.getId().equals(productId)))
                .map(OrderDTO::new)
                .toList();
    }

}