package gordedmi.prodejnachladicichzarizeni.Repository;

import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findTopByCustomerIdOrderByIdDesc(Long customerId);
    List<Order> findOrdersByCustomerId(Long customerId);
}
