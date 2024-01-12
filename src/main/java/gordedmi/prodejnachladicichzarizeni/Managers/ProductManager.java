package gordedmi.prodejnachladicichzarizeni.Managers;

import gordedmi.prodejnachladicichzarizeni.DTO.OrderDTO;
import gordedmi.prodejnachladicichzarizeni.DTO.ProductDTO;
import gordedmi.prodejnachladicichzarizeni.DTO.ProductDetailsDTO;
import gordedmi.prodejnachladicichzarizeni.DTO.ReviewDTO;
import gordedmi.prodejnachladicichzarizeni.Entity.Order;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Entity.Review;
import gordedmi.prodejnachladicichzarizeni.Service.OrderService;
import gordedmi.prodejnachladicichzarizeni.Service.ProductService;
import gordedmi.prodejnachladicichzarizeni.Service.ReviewService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductManager {

    private final ProductService productService;
    private final ReviewService reviewService;
    private final OrderService orderService;

    public boolean deleteProductById(Long id) {
        Product product = productService.getProductById(id);
        if (product == null) {
            throw new EntityNotFoundException("Product with ID " + id + " not found.");
        }
        for (Order order : product.getOrders()) {
            order.getProducts().remove(product);
        }
        productService.deleteProductById(id);
        return true;
    }

    public ProductDetailsDTO getProductDetails(Long productId) {

        Product product = productService.getProductById(productId);
        if (product == null) {
            throw new EntityNotFoundException("Product with ID " + productId + " not found.");
        }
        ProductDetailsDTO productDetailsDTO = new ProductDetailsDTO(product);
        List<ReviewDTO> reviewDTOs = reviewService.getReviewsDTOByProductId(productId);
        List<OrderDTO> orderDTOs = orderService.getOrdersDTOByProductId(productId);
        productDetailsDTO.getReviews().addAll(reviewDTOs);
        productDetailsDTO.getOrders().addAll(orderDTOs);
        return productDetailsDTO;
    }
}
