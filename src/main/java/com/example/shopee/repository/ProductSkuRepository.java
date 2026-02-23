package com.example.shopee.repository;


import com.example.shopee.entity.ProductSku;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductSkuRepository extends JpaRepository<ProductSku, Long> {

    // Tìm SKU theo mã SKU
    Optional<ProductSku> findBySkuCode(String skuCode);
    List<ProductSku> findByProductId(Long productId);

    @Query("SELECT p.stockQuantity FROM ProductSku p WHERE p.id = :id")
    Integer getStockQuantityById(@Param("id") Long id);

    List<ProductSku> findByActiveTrue();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM ProductSku s WHERE s.id = :id")
    Optional<ProductSku> findByIdWithLock(Long id);
}