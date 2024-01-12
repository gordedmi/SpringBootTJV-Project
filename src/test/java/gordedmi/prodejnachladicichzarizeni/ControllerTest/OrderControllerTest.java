package gordedmi.prodejnachladicichzarizeni.ControllerTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import gordedmi.prodejnachladicichzarizeni.DTO.OrderDTO;
import gordedmi.prodejnachladicichzarizeni.Controller.OrderController;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Managers.OrderManager;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class OrderControllerTest {

    private MockMvc mockMvc;

    @Mock
    private OrderManager orderManager;

    @InjectMocks
    private OrderController orderController;

    @BeforeEach
    public void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();
    }

    @Test
    public void getAllOrders_ShouldReturnAllOrders() throws Exception {
        Order order1 = new Order();
        Order order2 = new Order();


        List<OrderDTO> orders = List.of(new OrderDTO(order1), new OrderDTO(order2));

        given(orderManager.getAllOrders()).willReturn(orders);

        mockMvc.perform(get("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(orders.size()));
    }
    @Test
    void createOrder_ShouldCreateOrder() throws Exception {
        OrderManager.OrderAddRequest addRequest = new OrderManager.OrderAddRequest(10.0, 1L, List.of(1L), "Test Address");
        OrderDTO createdOrder = new OrderDTO();
        createdOrder.setId(1L);

        given(orderManager.createOrder(any(OrderManager.OrderAddRequest.class))).willReturn(createdOrder);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(addRequest)))
                .andExpect(status().isCreated())
                .andExpect(content().string(containsString("Order added with ID: " + createdOrder.getId())));
    }

    @Test
    void deleteOrder_ShouldDeleteOrder() throws Exception {
        Long orderId = 1L;
        given(orderManager.deleteOrder(orderId)).willReturn(true);

        mockMvc.perform(delete("/api/orders/{id}", orderId))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Order with ID " + orderId + " deleted successfully.")));
    }

    @Test
    void editOrder_ShouldEditOrder() throws Exception {
        Long orderId = 1L;
        OrderManager.OrderAddRequest updateRequest = new OrderManager.OrderAddRequest(20.0, 1L, List.of(2L), "New Test Address");

        doNothing().when(orderManager).editOrder(eq(orderId), anyList(), anyString(), any());

        mockMvc.perform(put("/api/orders/{id}", orderId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(updateRequest)))
                .andExpect(status().isOk());
    }
}

