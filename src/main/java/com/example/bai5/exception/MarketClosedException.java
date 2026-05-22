package com.example.bai5.exception;

// Exception để xử lý khi sàn chứng khoán đóng cửa ngoài khung giờ 09:00-15:00
public class MarketClosedException extends RuntimeException {
    public MarketClosedException(String message) {
        super(message);
    }
}

