package gordedmi.prodejnachladicichzarizeni.ControllerTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import gordedmi.prodejnachladicichzarizeni.Controller.ReviewController;
import gordedmi.prodejnachladicichzarizeni.DTO.ReviewDTO;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Entity.Review;
import gordedmi.prodejnachladicichzarizeni.Service.ProductService;
import gordedmi.prodejnachladicichzarizeni.Service.ReviewService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ReviewController.class)
public class ReviewControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReviewService reviewService;

    @MockBean
    private ProductService productService;

    @Test
    public void getReviewsByProductId_ShouldReturnReviews() throws Exception {
        Long productId = 1L;
        List<Review> reviews = Collections.singletonList(new Review()); // Set up your review details here
        when(reviewService.getReviewsByProductId(productId)).thenReturn(reviews);

        mockMvc.perform(get("/api/reviews/product/{productId}", productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(reviews.get(0).getId())));
    }

    @Test
    public void createReview_ShouldCreateReview() throws Exception {
        // Arrange
        Long productId = 1L;
        Product product = new Product();
        product.setId(productId);
        product.setName("Test Product");
        product.setDescription("Description");
        product.setPrice(10.0);
        product.setQuantityInStock(100);

        ReviewDTO reviewDTO = new ReviewDTO(null, 5, "Great product!", productId);

        Review review = new Review();
        review.setId(1L);
        review.setRating(5);
        review.setText("Great product!");
        review.setProduct(product);

        given(productService.getProductById(productId)).willReturn(product);
        given(reviewService.saveReview(any(Review.class))).willReturn(review);

        // Act & Assert
        mockMvc.perform(post("/api/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(reviewDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1))) // Проверяем, что возвращается id нового отзыва
                .andExpect(jsonPath("$.rating", is(5)))
                .andExpect(jsonPath("$.text", is("Great product!")));
    }



    @Test
    public void deleteReview_ShouldDeleteReview() throws Exception {
        Long reviewId = 1L;
        doNothing().when(reviewService).deleteReview(reviewId);

        mockMvc.perform(delete("/api/reviews/{id}", reviewId))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Review deleted successfully.")));
    }
}
