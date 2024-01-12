package gordedmi.prodejnachladicichzarizeni.ControllerTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import gordedmi.prodejnachladicichzarizeni.Controller.ProductController;
import gordedmi.prodejnachladicichzarizeni.DTO.ProductDetailsDTO;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Managers.ProductManager;
import gordedmi.prodejnachladicichzarizeni.Service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class ProductControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ProductService productService;

    @Mock
    private ProductManager productManager;

    @InjectMocks
    private ProductController productController;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(productController).build();
    }

    @Test
    public void getAllProducts_ShouldReturnProducts() throws Exception {
        Product product = new Product();
        product.setId(1L);
        product.setName("Test Product");

        given(productService.getAllProducts()).willReturn(List.of(product));

        // Act & Assert
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(product.getId().intValue())))
                .andExpect(jsonPath("$[0].name", is(product.getName())));
    }

    @Test
    public void addNewProduct_ShouldAddProduct() throws Exception {
        Product product = new Product();
        product.setId(1L);
        product.setName("New Product");

        given(productService.addNewProduct(any(Product.class))).willReturn(product);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(product)))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("new product added")));
    }

    @Test
    public void editProductById_ShouldEditProduct() throws Exception {
        Long productId = 1L;
        Product editedProduct = new Product();
        editedProduct.setId(productId);
        editedProduct.setName("Updated Product");

        given(productService.editProductById(any(Product.class), eq(productId))).willReturn(editedProduct);

        mockMvc.perform(put("/api/products/{id}", productId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(editedProduct)))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Product edited")));
    }

    @Test
    public void getProductById_ShouldReturnProduct() throws Exception {
        Long productId = 1L;
        Product product = new Product();
        product.setId(productId);
        product.setName("Test Product");

        given(productService.getProductById(productId)).willReturn(product);

        mockMvc.perform(get("/api/products/{id}", productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(productId.intValue())))
                .andExpect(jsonPath("$.name", is(product.getName())));
    }

    @Test
    public void getProductDetails_ShouldReturnProductDetails() throws Exception {
        Long productId = 1L;
        ProductDetailsDTO productDetails = new ProductDetailsDTO();
        productDetails.setId(productId);
        productDetails.setName("Test Product Details");

        given(productManager.getProductDetails(productId)).willReturn(productDetails);

        mockMvc.perform(get("/api/products/{id}/details", productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(productId.intValue())))
                .andExpect(jsonPath("$.name", is(productDetails.getName())));
    }

}
