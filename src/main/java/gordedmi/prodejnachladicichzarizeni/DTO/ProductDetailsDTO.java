package gordedmi.prodejnachladicichzarizeni.DTO;

import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDetailsDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private List<ReviewDTO> reviews = new ArrayList<>();
    private List<OrderDTO> orders = new ArrayList<>();

    public ProductDetailsDTO(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.description = product.getDescription();
        this.price = product.getPrice();
    }
}
