package gordedmi.prodejnachladicichzarizeni.DTO;

import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer quantityInStock;
    private List<ReviewDTO> reviews;


    public ProductDTO(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.description = product.getDescription();
        this.price = product.getPrice();
        this.quantityInStock = product.getQuantityInStock();


        if(product.getReviews() != null) {
            this.reviews = product.getReviews().stream()
                    .map(ReviewDTO::new)
                    .collect(Collectors.toList());
        }
    }
}
