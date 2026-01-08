package com.example.inMemoryCaching;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;


    public Product saveProduct(Product product) {
        productRepository.findById(product.getName())
                .ifPresent(p -> {
                    throw new ProductAlreadyExistsException(
                            "Product already exists with name: " + product.getName()
                    );
                });
        return productRepository.save(product);
    }


    @Cacheable(value = "products", key = "#name")
    public Product getProduct(String name) {
        return productRepository.findById(name)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found: " + name)
                );
    }


    @CachePut(value = "products", key = "#name")
    public Product updateQuantity(String name, int quantity) {
        int updated = productRepository.updateQuantityByName(name, quantity);

        if (updated == 0) {
            throw new ProductNotFoundException("Product not found: " + name);
        }

        return productRepository.findById(name).get();
    }


    @CacheEvict(value = "products", key = "#name")
    public void deleteProduct(String name) {
        if (!productRepository.existsById(name)) {
            throw new ProductNotFoundException("Product not found: " + name);
        }
        productRepository.deleteById(name);
    }

}
