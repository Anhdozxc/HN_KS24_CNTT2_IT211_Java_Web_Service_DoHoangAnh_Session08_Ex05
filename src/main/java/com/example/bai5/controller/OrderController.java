package com.example.bai5.controller;

import com.example.bai5.dto.OrderResponse;
import com.example.bai5.dto.PlaceOrderRequest;
import com.example.bai5.entity.StockOrder;
import com.example.bai5.service.PlaceOrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// REST Controller để xử lý các endpoint giao dịch chứng khoán
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final PlaceOrderService placeOrderService;

    public OrderController(PlaceOrderService placeOrderService) {
        this.placeOrderService = placeOrderService;
    }

    /**
     * Endpoint: POST /api/orders/place
     * Mở Đặt lệnh giao dịch chứng khoán
     *
     * Tham số:
     *   - Header X-User: Tên người dùng (bắt buộc)
     *   - Request Body: Thông tin lệnh (stockCode, quantity, price, orderType)
     *
     * Luồng xử lý:
     * 1. Lấy tên người dùng từ header X-User
     * 2. Gọi PlaceOrderService.placeOrder() sẽ kích hoạt chuỗi 3 Aspect theo thứ tự:
     *    - LoggingAspect (@Order(1)): Ghi log
     *    - TradingTimeAspect (@Order(2)): Kiểm tra thời gian sàn
     *    - BalanceValidationAspect (@Order(3)): Kiểm tra số dư tài khoản
     * 3. Nếu vượt qua, PlaceOrderService sẽ chạy logic lõi để lưu lệnh
     * 4. Trả về response thành công hoặc thất bại
     */
    @PostMapping("/place")
    public ResponseEntity<OrderResponse> placeOrder(
            @RequestHeader("X-User") String username,
            @RequestBody PlaceOrderRequest request) {

        try {
            // Gọi service để đặt lệnh (sẽ kích hoạt các Aspect)
            StockOrder order = placeOrderService.placeOrder(request, username);

            // Trả về response thành công
            OrderResponse response = new OrderResponse(
                true,
                "Lệnh giao dịch đã được đặt thành công",
                order
            );

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // Nếu có exception, sẽ được xử lý bởi GlobalExceptionHandler
            throw e;
        }
    }
}

