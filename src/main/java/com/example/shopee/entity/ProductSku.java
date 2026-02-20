package com.example.shopee.entity;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
@Table(name = "product_skus")
@Data
public class ProductSku {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private String skuCode;
    private BigDecimal price;
    private Integer stockQuantity;
    @Column(name = "is_active")
    Boolean active = true;
    @Column(columnDefinition = "json")
    private String attributesJson;
}