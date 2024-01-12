package gordedmi.prodejnachladicichzarizeni.ServiceTest;

import gordedmi.prodejnachladicichzarizeni.Entity.Review;
import gordedmi.prodejnachladicichzarizeni.Repository.ReviewRepository;
import gordedmi.prodejnachladicichzarizeni.Service.ReviewService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class ReviewServiceTest {

    @Autowired
    private ReviewService reviewService;

    @MockBean
    private ReviewRepository reviewRepository;

    @Test
    void testGetAllReviews() {
        List<Review> reviews = Arrays.asList(new Review(), new Review());
        when(reviewRepository.findAll()).thenReturn(reviews);

        List<Review> foundReviews = reviewService.getAllReviews();
        assertFalse(foundReviews.isEmpty());
        assertEquals(2, foundReviews.size());
    }

    @Test
    void testGetReviewById() {
        Review review = new Review();
        review.setId(1L);
        when(reviewRepository.findById(review.getId())).thenReturn(Optional.of(review));

        Review foundReview = reviewService.getReviewById(review.getId());
        assertNotNull(foundReview);
        assertEquals(review.getId(), foundReview.getId());
    }

    @Test
    void testGetReviewById_NotFound() {
        Long reviewId = 1L;
        when(reviewRepository.findById(reviewId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> reviewService.getReviewById(reviewId));
    }

    @Test
    void testSaveReview() {
        Review review = new Review();
        review.setId(1L);
        // Задайте остальные свойства для review
        when(reviewRepository.save(any(Review.class))).thenReturn(review);

        Review savedReview = reviewService.saveReview(review);
        assertNotNull(savedReview);
        assertEquals(review.getId(), savedReview.getId());
    }

    @Test
    void testDeleteReview() {
        Long reviewId = 1L;
        when(reviewRepository.existsById(reviewId)).thenReturn(true);
        doNothing().when(reviewRepository).deleteById(reviewId);

        reviewService.deleteReview(reviewId);

        verify(reviewRepository).deleteById(reviewId);
    }

    @Test
    void testDeleteReview_NotFound() {
        Long reviewId = 1L;
        when(reviewRepository.existsById(reviewId)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> reviewService.deleteReview(reviewId));
    }
}
