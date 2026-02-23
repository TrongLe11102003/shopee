package com.example.shopee.dto.response;

import com.example.shopee.entity.CartItem;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CartResponse {
    List<CartItem> items;
    Double totalPrice;
    Integer totalItems;
}