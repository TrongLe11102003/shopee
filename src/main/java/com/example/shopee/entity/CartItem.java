package com.example.shopee.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import jakarta.persistence.Id;

@Entity
@Table(name = "cart_items")
@Data
@Builder
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_sku_id")
    private ProductSku productSku;

    private Integer quantity;

}
