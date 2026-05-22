package com.example.bai5.exception;

// Exception để xử lý lỗi validation đầu vào (quantity không là bội số 100, stockCode không hợp lệ)
public class InvalidOrderException extends RuntimeException {
    public InvalidOrderException(String message) {
        super(message);
    }
}

