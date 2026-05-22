package com.example.bai5.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO để gửi response về client
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private boolean success;    // Trạng thái thành công hay thất bại
    private String message;     // Thông điệp chi tiết
    private Object data;        // Dữ liệu trả về (có thể là null)
}

