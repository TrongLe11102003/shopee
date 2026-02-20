package com.example.shopee.service;

import com.example.shopee.entity.CartItem;
import com.example.shopee.entity.ProductSku;
import com.example.shopee.entity.User;
import com.example.shopee.repository.CartItemRepository;
import com.example.shopee.repository.ProductSkuRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CartItemService {
    CartItemRepository cartItemRepository;
    ProductSkuRepository skuRepository;

    @Transactional
    public CartItem addToCart(User user, Long skuId, Integer quantity) {
        // 1. Kiểm tra tồn kho từ ProductSkuRepository
        ProductSku sku = skuRepository.findById(skuId)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        if (sku.getStockQuantity() < quantity) {
            throw new RuntimeException("Số lượng trong kho không đủ");
        }

        // 2. Tìm item đã có trong giỏ hàng
        return cartItemRepository.findByUserIdAndProductSkuId(user.getId(), skuId)
                .map(item -> {
                    item.setQuantity(item.getQuantity() + quantity);
                    return cartItemRepository.save(item);
                })
                .orElseGet(() -> cartItemRepository.save(CartItem.builder()
                        .user(user)
                        .productSku(sku)
                        .quantity(quantity)
                        .build()));
    }

    public List<CartItem> getMyCart(Long userId) {
        return cartItemRepository.findAllByUserIdWithSku(userId);
    }
}