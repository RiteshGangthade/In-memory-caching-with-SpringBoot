package com.example.inMemoryCaching;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, String> {


    Optional<Product> findByName(String name);


    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = :quantity WHERE p.name = :name")
    int updateQuantityByName(@Param("name") String name,
                             @Param("quantity") int quantity);


    @Transactional
    void deleteByName(String name);
}
