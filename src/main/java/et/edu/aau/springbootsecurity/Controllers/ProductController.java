package et.edu.aau.springbootsecurity.Controllers;

import et.edu.aau.springbootsecurity.Services.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService= productService;
    }
    @GetMapping
    public String listProducts() {
        return productService.listProducts();
    }

    @GetMapping("/{id}")
    public String getProduct(@PathVariable Long id) {
        return productService.getProducts(id);
    }

    @PostMapping
    public String createProduct() {
        return productService.createProduct();
    }
}
