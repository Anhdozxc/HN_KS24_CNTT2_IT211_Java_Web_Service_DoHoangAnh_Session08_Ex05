package com.example.bai5.exception;

// Exception để xử lý khi giá đặt mua lệch quá 7% so với giá tham chiếu (100.0)
public class MarginViolationException extends RuntimeException {
    public MarginViolationException(String message) {
        super(message);
    }
}

