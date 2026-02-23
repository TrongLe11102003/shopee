package com.example.shopee.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    private List<Long> cartItemIds;
    private String address;
    private String phone;
    private String paymentMethod;
    private String note;
}