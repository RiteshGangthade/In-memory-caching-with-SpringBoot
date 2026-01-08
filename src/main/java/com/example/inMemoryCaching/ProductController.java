package com.example.inMemoryCaching;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.saveProduct(product));
    }

    @GetMapping
    public ResponseEntity<Product> getProduct(@RequestParam String name) {
        return ResponseEntity.ok(productService.getProduct(name));
    }

    @PutMapping
    public ResponseEntity<Product> updateQuantity(@RequestParam String name,
                                                  @RequestParam int quantity) {
        return ResponseEntity.ok(productService.updateQuantity(name, quantity));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteProduct(@RequestParam String name) {
        productService.deleteProduct(name);
        return ResponseEntity.noContent().build();
    }
}
