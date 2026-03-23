package et.edu.aau.springbootsecurity.Services;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @PreAuthorize("hasAuthority('READ_PRODUCTS')")
    public String listProducts() {
        return "Listing products";
    }

    @PreAuthorize("hasAuthority('READ_PRODUCTS')")
    public String getProducts(Long id) {
        return "Product" + id;
    }

    @PreAuthorize("hasAuthority('CREATE_PRODUCTS')")
    public String createProduct() {
        return "Product created";
    }
}
