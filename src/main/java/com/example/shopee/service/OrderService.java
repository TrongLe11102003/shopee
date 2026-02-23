package com.example.shopee.service;

import com.example.shopee.dto.request.OrderRequest;
import com.example.shopee.entity.*;
import com.example.shopee.enums.OrderStatus;
import com.example.shopee.repository.CartItemRepository;
import com.example.shopee.repository.OrderRepository;
import com.example.shopee.repository.ProductSkuRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OrderService {
    OrderRepository orderRepository;
    CartItemRepository cartItemRepository;
    ProductSkuRepository skuRepository;

    @Transactional
    public List<Order> createOrders(User user, OrderRequest request) {

        List<CartItem> cartItems = cartItemRepository.findAllById(request.getCartItemIds());
        if (cartItems.isEmpty()) throw new RuntimeException("Giỏ hàng trống!");

        Map<Shop, List<CartItem>> itemsByShop = cartItems.stream()
                .collect(Collectors.groupingBy(item -> item.getProductSku().getProduct().getShop()));

        List<Order> savedOrders = new ArrayList<>();

        for (Map.Entry<Shop, List<CartItem>> entry : itemsByShop.entrySet()) {
            Shop shop = entry.getKey();
            List<CartItem> shopItems = entry.getValue();

            Order order = Order.builder()
                    .user(user)
                    .shop(shop)
                    .shippingAddress(request.getAddress())
                    .phoneNumber(request.getPhone())
                    .paymentMethod(request.getPaymentMethod())
                    .note(request.getNote())
                    .status(OrderStatus.PENDING)
                    .shippingFee(BigDecimal.valueOf(30000))
                    .build();

            BigDecimal totalAmount = BigDecimal.ZERO;
            List<OrderItem> orderItems = new ArrayList<>();

            for (CartItem item : shopItems) {
                ProductSku sku = skuRepository.findByIdWithLock(item.getProductSku().getId())
                        .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

                if (sku.getStockQuantity() < item.getQuantity()) {
                    throw new RuntimeException("Sản phẩm " + sku.getSkuCode() + " không đủ hàng!");
                }

                sku.setStockQuantity(sku.getStockQuantity() - item.getQuantity());
                skuRepository.save(sku);

                OrderItem orderItem = OrderItem.builder()
                        .order(order)
                        .productSku(sku)
                        .quantity(item.getQuantity())
                        .priceAtPurchase(sku.getPrice())
                        .build();

                orderItems.add(orderItem);
                totalAmount = totalAmount.add(sku.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            }

            order.setItems(orderItems);
            order.setTotalAmount(totalAmount);
            order.setFinalAmount(totalAmount.add(order.getShippingFee()));

            savedOrders.add(orderRepository.save(order));
        }

        cartItemRepository.deleteAll(cartItems);

        return savedOrders;
    }
}