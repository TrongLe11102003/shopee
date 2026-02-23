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

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CartItemService {
    CartItemRepository cartItemRepository;
    ProductSkuRepository skuRepository;

    @Transactional
    public CartItem addToCart(User user, Long skuId, Integer quantity) {
        ProductSku sku = skuRepository.findById(skuId)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        if (sku.getStockQuantity() < quantity) {
            throw new RuntimeException("Số lượng trong kho không đủ");
        }


        CartItem cartItem = cartItemRepository.findByUserIdAndProductSkuId(user.getId(), skuId)
                .orElseGet(() -> CartItem.builder()
                        .user(user)
                        .productSku(sku)
                        .quantity(0)
                        .build());

        cartItem.setQuantity(cartItem.getQuantity() + quantity);
        return cartItemRepository.saveAndFlush(cartItem);
    }

    public List<CartItem> getMyCart(Long userId) {
        return cartItemRepository.findAllByUserIdWithSku(userId);
    }

    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }
}