package gordedmi.prodejnachladicichzarizeni.ServiceTest;

import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.HelperFunction.HelperTestClass;
import gordedmi.prodejnachladicichzarizeni.Repository.ProductRepository;
import gordedmi.prodejnachladicichzarizeni.Service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @MockBean
    private ProductRepository productRepository;

    @Test
    void testGetProductById() {
        Product product = HelperTestClass.createTestProduct();
        when(productRepository.findById(product.getId())).thenReturn(java.util.Optional.of(product));

        Product foundProduct = productService.getProductById(product.getId());
        assertNotNull(foundProduct);
        assertEquals(product.getId(), foundProduct.getId());
    }

    @Test
    void testSaveProduct() {
        Product product = HelperTestClass.createTestProduct();
        when(productRepository.save(product)).thenReturn(product);

        Product savedProduct = productService.save(product);
        assertNotNull(savedProduct);
        assertEquals(product.getId(), savedProduct.getId());
    }

    @Test
    void testGetNonExistingProductById() {
        when(productRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> productService.getProductById(999L));
    }

}
