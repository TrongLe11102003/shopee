package com.example.shopee.repository;

import com.example.shopee.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    @Query("SELECT p FROM Product p " +
            "LEFT JOIN FETCH p.skus " +
            "LEFT JOIN FETCH p.category " +
            "LEFT JOIN FETCH p.shop " +
            "WHERE p.id = :id")
    Optional<Product> findDetailById(@Param("id") Long id);
}