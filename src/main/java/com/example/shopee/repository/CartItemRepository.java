package com.example.shopee.repository;

import com.example.shopee.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    @Query("SELECT c FROM CartItem c JOIN FETCH c.productSku WHERE c.user.id = :userId")
    List<CartItem> findAllByUserIdWithSku(@Param("userId") Long userId);

    Optional<CartItem> findByUserIdAndProductSkuId(Long userId, Long productSkuId);

    @Modifying
    @Query("DELETE FROM CartItem c WHERE c.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);

    Long countByUserId(Long userId);

    List<CartItem> findByUserId(Long userId);
}

