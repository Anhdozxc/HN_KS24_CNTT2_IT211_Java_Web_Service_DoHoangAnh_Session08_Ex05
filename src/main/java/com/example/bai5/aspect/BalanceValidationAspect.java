package com.example.bai5.aspect;

import com.example.bai5.dto.PlaceOrderRequest;
import com.example.bai5.exception.InsufficientFundsException;
import com.example.bai5.repository.AccountBalanceRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// Aspect @Order(3): Kiểm tra số dư tài khoản từ database
// Chạy THỨ BA sau TradingTimeAspect
@Aspect
@Component
@Order(3)
public class BalanceValidationAspect {

    private final AccountBalanceRepository accountBalanceRepository;

    public BalanceValidationAspect(AccountBalanceRepository accountBalanceRepository) {
        this.accountBalanceRepository = accountBalanceRepository;
    }

    @Before("execution(* com.example.bai5.service.PlaceOrderService.placeOrder(..)) && args(request, username)")
    public void validateBalance(JoinPoint joinPoint, PlaceOrderRequest request, String username) {
        System.out.println("=== BALANCE VALIDATION ASPECT (Order 3) ===");
        System.out.println("Tên tài khoản: " + username);

        // Tính số tiền cần thiết
        Double requiredAmount = request.getQuantity() * request.getPrice();
        System.out.println("Số tiền cần thiết: " + requiredAmount + " VND");

        // Tìm kiếm tài khoản từ database
        var accountBalance = accountBalanceRepository.findByUsername(username)
            .orElseThrow(() -> {
                System.out.println(" Không tìm thấy tài khoản!");
                System.out.println("===========================================\n");
                return new InsufficientFundsException("Không tìm thấy tài khoản: " + username);
            });

        System.out.println("Số dư hiện tại: " + accountBalance.getCashAvailable() + " VND");

        // Kiểm tra xem số dư có đủ không
        if (accountBalance.getCashAvailable() < requiredAmount) {
            System.out.println(" Số dư tài khoản không đủ!");
            System.out.println("===========================================\n");
            throw new InsufficientFundsException(
                "Số dư không đủ. Cần: " + requiredAmount + " VND, Hiện có: " + accountBalance.getCashAvailable() + " VND"
            );
        }

        System.out.println("✓ Số dư tài khoản đủ");
        System.out.println("===========================================\n");
    }
}

