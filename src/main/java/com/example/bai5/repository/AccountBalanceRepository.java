package com.example.bai5.repository;

import com.example.bai5.entity.AccountBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

// Repository để quản lý dữ liệu số dư tài khoản từ database
@Repository
public interface AccountBalanceRepository extends JpaRepository<AccountBalance, Long> {
    // Tìm kiếm số dư tài khoản theo tên người dùng
    Optional<AccountBalance> findByUsername(String username);
}

