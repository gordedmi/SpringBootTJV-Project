package gordedmi.prodejnachladicichzarizeni.Service;

import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private static final Logger log = LoggerFactory.getLogger(ProductService.class);
    private final ProductRepository productRepository;

    @Transactional
    public Product save(Product product) {
        log.info("Saving product: {}", product);
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll();
    }

    @Transactional
    public Product addNewProduct(Product product) {
        log.info("Adding new product: {}", product);
        return productRepository.save(product);
    }

    @Transactional
    public void deleteProductById(Long id) {
        log.info("Deleting product with id: {}", id);
        if (!productRepository.existsById(id)) {
            log.error("Product with id {} not found", id);
            throw new EntityNotFoundException("Product with id " + id + " not found");
        }
        productRepository.deleteById(id);
    }

    @Transactional
    public Product editProductById(Product editedProduct, Long id) {
        log.info("Editing product with id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product with id " + id + " not found"));

        product.setName(editedProduct.getName());
        product.setDescription(editedProduct.getDescription());
        product.setPrice(editedProduct.getPrice());
        return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        log.info("Fetching product by id: {}", id);
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product with id " + id + " not found"));
    }

    public List<Product> getProductsByIds(List<Long> ids) {
        log.info("Fetching products by ids: {}", ids);
        return productRepository.findAllById(ids);
    }
}
