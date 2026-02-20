package com.example.shopee.dto.request;

import lombok.Data;

@Data
public class CartRequest {
    private Long productSkuId;
    private Integer quantity;
}
