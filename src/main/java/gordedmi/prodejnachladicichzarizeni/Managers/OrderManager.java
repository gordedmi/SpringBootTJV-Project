package gordedmi.prodejnachladicichzarizeni.Managers;

import gordedmi.prodejnachladicichzarizeni.DTO.OrderDTO;
import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Enums.OrderStatus;
import gordedmi.prodejnachladicichzarizeni.Service.CustomerService;
import gordedmi.prodejnachladicichzarizeni.Service.OrderService;
import gordedmi.prodejnachladicichzarizeni.Service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderManager {

    private final OrderService orderService;
    private final ProductService productService;
    private final CustomerService customerService;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class OrderAddRequest {
        private Double totalPrice;
        private Long customerId;
        private List<Long> products;
        private String address;

    }
    private Order checkForExistingOrderForUser(Long userId) {
        return orderService.getLastOrderByCustomerId(userId);
    }

    @Transactional
    public OrderDTO createOrder(OrderAddRequest orderAddRequest) throws IOException {
        Customer customer = customerService.getCustomerById(orderAddRequest.getCustomerId());
        if (customer == null) {
            throw new IOException("Customer with ID " + orderAddRequest.getCustomerId() + " not found.");
        }

        Order existingOrder = checkForExistingOrderForUser(customer.getId());
        if (existingOrder != null) {
            List<Product> additionalProducts = productService.getProductsByIds(orderAddRequest.getProducts());
            existingOrder.getProducts().addAll(additionalProducts);

            double additionalTotalPrice = additionalProducts.stream()
                    .mapToDouble(Product::getPrice)
                    .sum();
            existingOrder.setTotalPrice(existingOrder.getTotalPrice() + additionalTotalPrice);

            orderService.updateOrder(existingOrder);
            return new OrderDTO(existingOrder);
        }
        else {
            // Создание нового заказа
            List<Product> productList = productService.getProductsByIds(orderAddRequest.getProducts());
            Order newOrder = new Order();
            String address = Optional.ofNullable(orderAddRequest.getAddress()).orElse(customer.getAddress());
            newOrder.setCustomer(customer);
            newOrder.setAddress(address);
            newOrder.setProducts(productList);
            double calculatedTotalPrice = productList.stream()
                    .mapToDouble(Product::getPrice)
                    .sum();
            newOrder.setTotalPrice(calculatedTotalPrice);
            newOrder.setStatus(OrderStatus.NEW);
            newOrder.setDate(new Date());
            Order createdOrder = orderService.createOrder(newOrder);
            return new OrderDTO(createdOrder);
        }
    }



    public void editOrder(Long orderId, List<Long> productIds, String address, String notion) {
        Order order = orderService.getOrderById(orderId);
        if (order == null) {
            throw new EntityNotFoundException("Order with ID " + orderId + " not found.");
        }

        List<Product> updatedProductList = productService.getProductsByIds(productIds);
        order.setProducts(updatedProductList);

        orderService.updateOrder(order);
    }

    @Transactional
    public boolean deleteOrder(Long orderId) {
        Order order = orderService.getOrderById(orderId);
        if (order == null) {
            throw new EntityNotFoundException("Order with ID " + orderId + " not found.");
        }

        Customer customer = order.getCustomer();
        if (customer != null) {
            customer.getOrders().remove(order);
            customerService.save(customer);
        }

        List<Product> products = order.getProducts();
        if (products != null) {
            for (Product product : products) {
                product.getOrders().remove(order);
                productService.save(product);
            }
        }
        orderService.deleteOrder(orderId);
        return true;
    }


    public OrderDTO getOrderById(Long id) {
        Order order = orderService.getOrderById(id);
        if (order == null) {
            throw new EntityNotFoundException("Order with ID " + id + " not found.");
        }
        return new OrderDTO(order);
    }

    public List<OrderDTO> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        List<OrderDTO> orderDTOs = new ArrayList<>();
        for (Order order : orders) {
            orderDTOs.add(new OrderDTO(order));
        }
        return orderDTOs;
    }

}
