package gordedmi.prodejnachladicichzarizeni.DTO;

import gordedmi.prodejnachladicichzarizeni.Entity.Review;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {
    private Long id;
    private Integer rating;
    private String text;
    private Long productId;

    public ReviewDTO(Review review) {
        this.id = review.getId();
        this.rating = review.getRating();
        this.text = review.getText();
        this.productId = review.getProduct().getId();
    }
}
