package com.example.shopee.controller;

import com.example.shopee.dto.request.OrderRequest;
import com.example.shopee.dto.response.ApiResponse;
import com.example.shopee.entity.Order;
import com.example.shopee.entity.User;
import com.example.shopee.repository.OrderRepository;
import com.example.shopee.repository.UserRepository;
import com.example.shopee.service.OrderService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OrderController {
    OrderService orderService;
    UserRepository userRepository;
    OrderRepository orderRepository;

    @PostMapping
    public ApiResponse<String> placeOrder(@RequestBody OrderRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        orderService.createOrders(user, request);

        return ApiResponse.<String>builder()
                .result("Đặt hàng thành công!")
                .build();
    }

    @GetMapping("/{orderId}")
    public ApiResponse<Order> getOrderDetail(@PathVariable Long orderId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng"));

        if (!order.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Bạn không có quyền xem đơn hàng này");
        }

        return ApiResponse.<Order>builder()
                .result(order)
                .build();
    }

    @GetMapping("/history")
    public ApiResponse<List<Order>> getOrderHistory() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        List<Order> orders = orderRepository.findAllByUserIdOrderByCreatedAtDesc(user.getId());

        return ApiResponse.<List<Order>>builder()
                .result(orders)
                .build();
    }
}