package gordedmi.prodejnachladicichzarizeni.Repository;

import gordedmi.prodejnachladicichzarizeni.Entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    // Получение всех отзывов по идентификатору продукта
    List<Review> findByProductId(Long productId);
}
