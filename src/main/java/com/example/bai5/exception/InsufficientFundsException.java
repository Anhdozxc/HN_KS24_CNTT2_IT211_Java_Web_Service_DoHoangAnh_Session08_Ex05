package com.example.bai5.exception;

// Exception để xử lý khi số dư tài khoản không đủ
public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

