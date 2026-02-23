package com.example.shopee.repository;

import com.example.shopee.entity.Order;
import com.example.shopee.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
//    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Order> findAllByUserIdOrderByCreatedAtDesc(Long id);
}

