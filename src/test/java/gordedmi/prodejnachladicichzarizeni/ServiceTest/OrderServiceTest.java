package gordedmi.prodejnachladicichzarizeni.ServiceTest;

import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.HelperFunction.HelperTestClass;
import gordedmi.prodejnachladicichzarizeni.Repository.OrderRepository;
import gordedmi.prodejnachladicichzarizeni.Service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @MockBean
    private OrderRepository orderRepository;

    @Test
    void testGetAllOrders() {
        when(orderRepository.findAll()).thenReturn(HelperTestClass.createTestOrdersList());
        List<Order> foundOrders = orderService.getAllOrders();
        assertNotNull(foundOrders);
        assertFalse(foundOrders.isEmpty());
        assertEquals(1, foundOrders.size());
    }


    @Test
    void testGetOrderById() {
        Order testOrder = HelperTestClass.createTestOrder();
        when(orderRepository.findById(testOrder.getId())).thenReturn(java.util.Optional.of(testOrder));
        Order foundOrder = orderService.getOrderById(testOrder.getId());
        assertNotNull(foundOrder);
        assertEquals(testOrder.getId(), foundOrder.getId());
    }

    @Test
    void testCreateOrder() {
        Order testOrder = HelperTestClass.createTestOrder();
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);
        Order savedOrder = orderService.createOrder(testOrder);
        assertNotNull(savedOrder);
        assertEquals(testOrder.getId(), savedOrder.getId());
    }

    @Test
    void testDeleteOrder() {
        Order testOrder = HelperTestClass.createTestOrder();
        when(orderRepository.existsById(testOrder.getId())).thenReturn(true);
        doNothing().when(orderRepository).deleteById(testOrder.getId());
        orderService.deleteOrder(testOrder.getId());
        verify(orderRepository).deleteById(testOrder.getId());
    }

    @Test
    void testUpdateOrder() {
        Order testOrder = HelperTestClass.createTestOrder();
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);
        orderService.updateOrder(testOrder);
        verify(orderRepository).save(testOrder);
    }

    @Test
    void testDeleteOrdersByCustomer() {
        Order testOrder = HelperTestClass.createTestOrder();
        when(orderRepository.findOrdersByCustomerId(testOrder.getCustomer().getId()))
                .thenReturn(java.util.Collections.singletonList(testOrder));
        doNothing().when(orderRepository).delete(any(Order.class));
        orderService.deleteOrdersByCustomer(testOrder.getCustomer());
        verify(orderRepository, times(1)).delete(testOrder);
    }
}
