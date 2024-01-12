package gordedmi.prodejnachladicichzarizeni.Service;

import gordedmi.prodejnachladicichzarizeni.DTO.ReviewDTO;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Entity.Review;
import gordedmi.prodejnachladicichzarizeni.Repository.ReviewRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    private static final Logger log = LoggerFactory.getLogger(ReviewService.class);
    private final ReviewRepository reviewRepository;

    @Autowired
    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getAllReviews() {
        log.info("Fetching all reviews");
        return reviewRepository.findAll();
    }

    public Review getReviewById(Long id) {
        log.info("Fetching review by id: {}", id);
        return reviewRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Review with id " + id + " not found"));
    }

    public Review saveReview(Review review) {
        log.info("Saving new review: {}", review);
        return reviewRepository.save(review);
    }

    public void deleteReview(Long id) {
        log.info("Deleting review with id: {}", id);
        if (!reviewRepository.existsById(id)) {
            throw new EntityNotFoundException("Review with id " + id + " not found");
        }
        reviewRepository.deleteById(id);
    }

    public List<ReviewDTO> getReviewsDTOByProductId(Long productId) {
        log.info("Fetching reviews by product id: {}", productId);
        List<Review> reviews = getAllReviews();
        return reviews.stream()
                .filter(review -> review.getProduct().getId().equals(productId))
                .map(ReviewDTO::new)
                .toList();
    }
    public List<Review> getReviewsByProductId(Long productId) {
        log.info("Fetching reviews for product id: {}", productId);
        return reviewRepository.findAll()
                .stream()
                .filter(review -> review.getProduct().getId().equals(productId))
                .collect(Collectors.toList());
    }
}

