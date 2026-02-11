package ac.rw.restfullApiAssignment.controller.ecommerce;

import ac.rw.restfullApiAssignment.model.ecommerce.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;
    
    // Initialize with 10 products
    public ProductController() {
        products.add(new Product(nextId++, "iPhone 15 Pro", 
                "Latest Apple smartphone", 999.99, "Electronics", 50, "Apple"));
        products.add(new Product(nextId++, "Samsung Galaxy S24", 
                "Android flagship phone", 899.99, "Electronics", 40, "Samsung"));
        products.add(new Product(nextId++, "MacBook Pro", 
                "Professional laptop", 1999.99, "Electronics", 25, "Apple"));
        products.add(new Product(nextId++, "Nike Air Max", 
                "Running shoes", 129.99, "Footwear", 100, "Nike"));
        products.add(new Product(nextId++, "Adidas Ultraboost", 
                "Premium running shoes", 149.99, "Footwear", 75, "Adidas"));
        products.add(new Product(nextId++, "Sony WH-1000XM5", 
                "Noise cancelling headphones", 349.99, "Electronics", 30, "Sony"));
        products.add(new Product(nextId++, "Levi's 501 Jeans", 
                "Classic denim jeans", 79.99, "Clothing", 200, "Levi's"));
        products.add(new Product(nextId++, "Canon EOS R6", 
                "Mirrorless camera", 2499.99, "Electronics", 15, "Canon"));
        products.add(new Product(nextId++, "North Face Jacket", 
                "Waterproof winter jacket", 249.99, "Clothing", 60, "The North Face"));
        products.add(new Product(nextId++, "Kindle Paperwhite", 
                "E-reader device", 139.99, "Electronics", 0, "Amazon"));
    }
    
    // GET /api/products - Get all products with pagination
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit) {
        
        // If pagination parameters provided
        if (page != null && limit != null && page > 0 && limit > 0) {
            int startIndex = (page - 1) * limit;
            int endIndex = Math.min(startIndex + limit, products.size());
            
            if (startIndex >= products.size()) {
                return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);
            }
            
            List<Product> paginatedProducts = products.subList(startIndex, endIndex);
            return new ResponseEntity<>(paginatedProducts, HttpStatus.OK);
        }
        
        // Return all products if no pagination
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
    
    // GET /api/products/{productId} - Get product by ID
    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                return new ResponseEntity<>(product, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // GET /api/products/category/{category} - Get by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> results = new ArrayList<>();
        
        for (Product product : products) {
            if (product.getCategory().equalsIgnoreCase(category)) {
                results.add(product);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // GET /api/products/brand/{brand} - Get by brand
    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<Product>> getProductsByBrand(@PathVariable String brand) {
        List<Product> results = new ArrayList<>();
        
        for (Product product : products) {
            if (product.getBrand().equalsIgnoreCase(brand)) {
                results.add(product);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // GET /api/products/search?keyword={keyword} - Search products
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        List<Product> results = new ArrayList<>();
        
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                product.getDescription().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(product);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // GET /api/products/price-range?min={min}&max={max} - Filter by price
    @GetMapping("/price-range")
    public ResponseEntity<List<Product>> getProductsByPriceRange(
            @RequestParam Double min, @RequestParam Double max) {
        List<Product> results = new ArrayList<>();
        
        for (Product product : products) {
            if (product.getPrice() >= min && product.getPrice() <= max) {
                results.add(product);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // GET /api/products/in-stock - Get in-stock products
    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> getInStockProducts() {
        List<Product> results = new ArrayList<>();
        
        for (Product product : products) {
            if (product.getStockQuantity() > 0) {
                results.add(product);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // POST /api/products - Add new product
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        product.setProductId(nextId++);
        products.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }
    
    // PUT /api/products/{productId} - Update product
    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId, 
                                                  @RequestBody Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(productId)) {
                updatedProduct.setProductId(productId);
                products.set(i, updatedProduct);
                return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // PATCH /api/products/{productId}/stock?quantity={quantity} - Update stock
    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId, 
                                                @RequestParam int quantity) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                product.setStockQuantity(quantity);
                return new ResponseEntity<>(product, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // DELETE /api/products/{productId} - Delete product
    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        boolean removed = products.removeIf(product -> product.getProductId().equals(productId));
        
        if (removed) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}