package gordedmi.prodejnachladicichzarizeni.Repository;

import gordedmi.prodejnachladicichzarizeni.Entity.Customer;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    public Optional<Customer> findById(Long id);
}
