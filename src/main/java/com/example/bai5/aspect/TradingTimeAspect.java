package com.example.bai5.aspect;

import com.example.bai5.exception.MarketClosedException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.time.LocalTime;

// Aspect @Order(2): Kiểm tra thời gian sàn chứng khoán (09:00 - 15:00)
// Chạy THỨ HAI sau LoggingAspect
@Aspect
@Component
@Order(2)
public class TradingTimeAspect {
    
    // Giờ mở sàn giao dịch
    private static final int MARKET_OPEN_HOUR = 9;    // 09:00
    private static final int MARKET_CLOSE_HOUR = 15;  // 15:00
    
    @Before("execution(* com.example.bai5.service.PlaceOrderService.placeOrder(..))")
    public void checkTradingTime(JoinPoint joinPoint) {
        // Lấy thời gian hiện tại
        LocalTime currentTime = LocalTime.now();
        
        System.out.println("=== TRADING TIME ASPECT (Order 2) ===");
        System.out.println("Thời gian hiện tại: " + currentTime);
        
        // Kiểm tra nếu thời gian hiện tại nằm trong khung giờ giao dịch
        if (currentTime.isBefore(LocalTime.of(MARKET_OPEN_HOUR, 0)) || 
            currentTime.isAfter(LocalTime.of(MARKET_CLOSE_HOUR, 0))) {
            System.out.println(" SÀN CHỨNG KHOÁN ĐÓNG CỬA!");
            System.out.println("====================================\n");
            throw new MarketClosedException(
                "Sàn chứng khoán chỉ mở cửa từ 09:00 đến 15:00. Thời gian hiện tại: " + currentTime
            );
        }
        
        System.out.println("✓ Sàn chứng khoán đang mở cửa");
        System.out.println("====================================\n");
    }
}

