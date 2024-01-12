package gordedmi.prodejnachladicichzarizeni.ControllerTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.BDDMockito.given;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Managers.CustomerManager;
import gordedmi.prodejnachladicichzarizeni.Service.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

@SpringBootTest
@AutoConfigureMockMvc
public class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerManager customerManager;

    @MockBean
    private CustomerService customerService;

    @Test
    void getAllCustomers_ShouldReturnCustomers() throws Exception {
        List<Customer> customerList = List.of(new Customer(/* инициализация */));
        given(customerService.getAllCustomers()).willReturn(customerList);
        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(customerList.get(0).getId())));
    }

    @Test
    void createCustomer_ShouldCreateCustomer() throws Exception {
        Customer customer = new Customer();
        customer.setId(1L);
        given(customerService.createCustomer(any(Customer.class))).willReturn(customer);
        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(customer)))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Customer added with ID: " + customer.getId())));
    }

    @Test
    void deleteCustomer_ShouldDeleteCustomer() throws Exception {
        Long customerId = 1L;
        doNothing().when(customerManager).deleteCustomerById(customerId);
        mockMvc.perform(delete("/api/customers/{id}", customerId))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Customer deleted successfully.")));
    }
}
