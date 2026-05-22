package com.example.bai5.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

// Entity đại diện cho một lệnh giao dịch chứng khoán
@Data
@NoArgsConstructor
@Entity
@Table(name = "stock_orders")
public class StockOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 3)
    private String stockCode;  // Mã chứng khoán (VD: VNM, HPG, FPT) - phải dài 3 ký tự

    @Column(nullable = false)
    private Integer quantity;  // Số lượng chứng khoán (phải là bội số 100)

    @Column(nullable = false)
    private Double price;  // Giá đặt lệnh

    @Column(nullable = false, length = 4)
    private String orderType;  // Loại lệnh: BUY hoặc SELL

    @Column(nullable = false, length = 50)
    private String username;  // Tên người dùng đặt lệnh (từ header X-User)

    @Column(nullable = false)
    private LocalDateTime createdAt;  // Thời gian tạo lệnh

    // Constructor để tạo order nhanh
    public StockOrder(String stockCode, Integer quantity, Double price, String orderType, String username) {
        this.stockCode = stockCode;
        this.quantity = quantity;
        this.price = price;
        this.orderType = orderType;
        this.username = username;
        this.createdAt = LocalDateTime.now();
    }
}

