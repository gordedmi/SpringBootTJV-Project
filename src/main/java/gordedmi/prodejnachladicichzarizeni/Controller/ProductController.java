package gordedmi.prodejnachladicichzarizeni.Controller;

import gordedmi.prodejnachladicichzarizeni.DTO.ProductDetailsDTO;
import gordedmi.prodejnachladicichzarizeni.Entity.Product;
import gordedmi.prodejnachladicichzarizeni.Managers.ProductManager;
import gordedmi.prodejnachladicichzarizeni.Service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;
    private final ProductManager productManager;

    @GetMapping
    public ResponseEntity<?> getAllProducts(){
        List<Product> productList = productService.getAllProducts();
        return ResponseEntity.ok(productList);
    }

    @PostMapping
    public ResponseEntity<String> addNewProduct(@RequestBody Product product){
        productService.addNewProduct(product);
        return ResponseEntity.ok("new product added");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable Long id) {
        try {
            boolean checkDelete = productManager.deleteProductById(id);
            if (checkDelete) {
                return ResponseEntity.ok("Product deleted");
            }
            return ResponseEntity.badRequest().body("Error");
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> editProductById(@RequestBody Product editedProduct, @PathVariable Long id) {
        try {
            Product product = productService.editProductById(editedProduct, id);
            return ResponseEntity.ok("Product edited");
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }



    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id){
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }
    @GetMapping("/{id}/details")
    public ResponseEntity<?> getProductDetails(@PathVariable Long id) {
        try {
            ProductDetailsDTO productDetails = productManager.getProductDetails(id);
            return ResponseEntity.ok(productDetails);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
