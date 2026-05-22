package com.example.bai5.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// Aspect @Order(1): Ghi nhận thông tin thô của lệnh đặt vào Console
// Chạy ĐẦU TIÊN trước tất cả các Aspect khác
@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Before("execution(* com.example.bai5.service.PlaceOrderService.placeOrder(..))")
    public void logOrderRequest(JoinPoint joinPoint) {
        // Lấy tham số từ method
        Object[] args = joinPoint.getArgs();

        System.out.println("=== LOGGING ASPECT (Order 1) ===");
        System.out.println("Phương thức: " + joinPoint.getSignature().getName());
        System.out.println("Tham số nhận được: ");
        for (int i = 0; i < args.length; i++) {
            System.out.println("  - Tham số " + i + ": " + args[i]);
        }
        System.out.println("Thời gian xử lý: " + System.currentTimeMillis());
        System.out.println("=================================\n");
    }
}

