package com.example.shopee.service;

import com.example.shopee.entity.Product;
import com.example.shopee.repository.ProductRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ProductService {
    ProductRepository productRepository;

    @Transactional
    public Product createProduct(Product request) {

        if (request.getSkus() != null && !request.getSkus().isEmpty()) {
            request.getSkus().forEach(sku -> {
                sku.setProduct(request);
            });
        }

        return productRepository.save(request);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(String.valueOf(id))
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
    public Product getProductDetail(Long id) {
        return productRepository.findDetailById(id)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại với ID: " + id));
    }
}