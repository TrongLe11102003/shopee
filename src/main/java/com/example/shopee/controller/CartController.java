package com.example.shopee.controller;

import com.example.shopee.dto.request.CartRequest;
import com.example.shopee.dto.response.ApiResponse;
import com.example.shopee.entity.CartItem;
import com.example.shopee.entity.User;
import com.example.shopee.repository.UserRepository;
import com.example.shopee.service.CartItemService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class CartController {
    CartItemService cartItemService;
    UserRepository userRepository;
    @PostMapping("/add")
    public ApiResponse<CartItem> addToCart(@RequestBody CartRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ApiResponse.<CartItem>builder()
                .result(cartItemService.addToCart(user, request.getProductSkuId(), request.getQuantity()))
                .build();
    }

    @GetMapping
    public ApiResponse<List<CartItem>> getCart() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ApiResponse.<List<CartItem>>builder()
                .result(cartItemService.getMyCart(user.getId()))
                .build();
    }
    @DeleteMapping("/{cartItemId}")
    public ApiResponse<String> removeFromCart(@PathVariable Long cartItemId) {
        cartItemService.removeFromCart(cartItemId);
        return ApiResponse.<String>builder()
                .result("Đã xóa sản phẩm khỏi giỏ hàng")
                .build();
    }

}