package gordedmi.prodejnachladicichzarizeni.Controller;

import gordedmi.prodejnachladicichzarizeni.DTO.OrderDTO;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Managers.OrderManager;
import gordedmi.prodejnachladicichzarizeni.Service.OrderService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    private final OrderManager orderManager;

    @GetMapping
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        List<OrderDTO> orders = orderManager.getAllOrders();
        if (orders.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(orders);
    }


    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
        try {
            OrderDTO orderDTO = orderManager.getOrderById(id);
            return ResponseEntity.ok(orderDTO);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody OrderManager.OrderAddRequest orderAddRequest) {
        try {
            OrderDTO createdOrder = orderManager.createOrder(orderAddRequest);
            return new ResponseEntity<>("Order added with ID: " + createdOrder.getId(), HttpStatus.CREATED);
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Long id) {
        try {
            boolean isDeleted = orderManager.deleteOrder(id);
            if (isDeleted) {
                String message = String.format("Order with ID %d deleted successfully.", id);
                return ResponseEntity.ok(message);
            } else {
                String message = String.format("Order with ID %d not found.", id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
            }
        } catch (EntityNotFoundException e) {
            String message = e.getMessage();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } catch (Exception e) {
            String message = "An error occurred while deleting the order.";
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(message);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editOrder(@PathVariable Long id, @RequestBody OrderManager.OrderAddRequest orderAddRequest) {
        try {
            orderManager.editOrder(id, orderAddRequest.getProducts(), orderAddRequest.getAddress(), null);
            return ResponseEntity.ok().build();
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while updating the order.");
        }
    }
}
