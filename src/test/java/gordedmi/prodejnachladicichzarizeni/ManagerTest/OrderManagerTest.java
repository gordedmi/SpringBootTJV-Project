package gordedmi.prodejnachladicichzarizeni.ManagerTest;

import gordedmi.prodejnachladicichzarizeni.DTO.OrderDTO;
import gordedmi.prodejnachladicichzarizeni.Managers.OrderManager;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.HelperFunction.HelperTestClass;
import gordedmi.prodejnachladicichzarizeni.Service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
public class OrderManagerTest {

    @Autowired
    private OrderManager orderManager;

    @MockBean
    private OrderService orderService;

    @Test
    void testGetAllOrdersDTO() {
        Order testOrder = HelperTestClass.createTestOrder();
        when(orderService.getAllOrders()).thenReturn(List.of(testOrder));
        List<OrderDTO> ordersDTO = orderManager.getAllOrders();
        List<OrderDTO> expectedOrdersDTO = List.of(testOrder).stream()
                .map(OrderDTO::new)
                .collect(Collectors.toList());

        assertEquals(expectedOrdersDTO.size(), ordersDTO.size(), "Same amount of orders should be returned");
        assertEquals(expectedOrdersDTO.get(0).getId(), ordersDTO.get(0).getId(), "ID of the order should be the same");
    }
}
