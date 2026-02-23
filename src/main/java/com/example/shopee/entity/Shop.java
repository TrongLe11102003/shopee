package com.example.shopee.entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;
@Entity
@Table(name = "shops")
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Shop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"shops", "passwordHash", "roles", "hibernateLazyInitializer", "handler"})
    private User user;

    private String name;
    private String description;

    @Column(name = "logo_url")
    private String logoUrl;

    @Column(name = "is_verified")
    private Boolean isVerified = false;

    @Column(precision = 2, scale = 1)
    private BigDecimal rating;

    @OneToMany(mappedBy = "shop")
    @JsonIgnoreProperties("shop") // Chỉ lấy thông tin product, không lấy ngược lại shop
    private List<Product> products;
}