package com.example.bai5.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO để nhận request từ client
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaceOrderRequest {
    private String stockCode;  // Mã chứng khoán
    private Integer quantity;  // Số lượng
    private Double price;      // Giá
    private String orderType;  // Loại lệnh (BUY/SELL)
}

