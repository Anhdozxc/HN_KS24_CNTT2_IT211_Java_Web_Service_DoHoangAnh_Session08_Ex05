package com.example.bai5.controller;

import com.example.bai5.dto.OrderResponse;
import com.example.bai5.exception.InsufficientFundsException;
import com.example.bai5.exception.InvalidOrderException;
import com.example.bai5.exception.MarginViolationException;
import com.example.bai5.exception.MarketClosedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Global Exception Handler để xử lý tất cả các exception trong ứng dụng
// Trả về HTTP 400 Bad Request kèm thông điệp chi tiết dưới dạng JSON
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Xử lý exception khi sàn chứng khoán đóng cửa (ngoài khung 09:00-15:00)
     */
    @ExceptionHandler(MarketClosedException.class)
    public ResponseEntity<OrderResponse> handleMarketClosedException(MarketClosedException e) {
        System.err.println("ERROR: " + e.getMessage());

        OrderResponse response = new OrderResponse(
            false,
            " SÀN CHỨNG KHOÁN ĐÓNG CỬA: " + e.getMessage(),
            null
        );

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(response);
    }

    /**
     * Xử lý exception khi số dư tài khoản không đủ
     */
    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<OrderResponse> handleInsufficientFundsException(InsufficientFundsException e) {
        System.err.println("ERROR: " + e.getMessage());

        OrderResponse response = new OrderResponse(
            false,
            " SỐ DƯ KHÔNG ĐỦ: " + e.getMessage(),
            null
        );

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(response);
    }

    /**
     * Xử lý exception khi giá lệch quá 7% so với giá tham chiếu
     */
    @ExceptionHandler(MarginViolationException.class)
    public ResponseEntity<OrderResponse> handleMarginViolationException(MarginViolationException e) {
        System.err.println("ERROR: " + e.getMessage());

        OrderResponse response = new OrderResponse(
            false,
            " LỆCH GIÁ QUÁ 7%: " + e.getMessage(),
            null
        );

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(response);
    }

    /**
     * Xử lý exception khi input không hợp lệ
     * (quantity không bội số 100, stockCode không hợp lệ, giá âm, ...)
     */
    @ExceptionHandler(InvalidOrderException.class)
    public ResponseEntity<OrderResponse> handleInvalidOrderException(InvalidOrderException e) {
        System.err.println("ERROR: " + e.getMessage());

        OrderResponse response = new OrderResponse(
            false,
            " INPUT KHÔNG HỢP LỆ: " + e.getMessage(),
            null
        );

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(response);
    }

    /**
     * Xử lý các exception khác (không dự kiến)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<OrderResponse> handleGenericException(Exception e) {
        System.err.println("ERROR: " + e.getMessage());
        e.printStackTrace();

        OrderResponse response = new OrderResponse(
            false,
            " LỖI NỘI BỘ: " + e.getMessage(),
            null
        );

        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(response);
    }
}

