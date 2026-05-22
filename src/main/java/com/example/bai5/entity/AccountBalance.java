package com.example.bai5.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

// Entity đại diện cho số dư tài khoản của người dùng
@Data
@NoArgsConstructor
@Entity
@Table(name = "account_balance")
public class AccountBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;  // Tên tài khoản người dùng

    @Column(nullable = false)
    private Double cashAvailable;  // Số tiền khả dụng (VND)

    // Constructor
    public AccountBalance(String username, Double cashAvailable) {
        this.username = username;
        this.cashAvailable = cashAvailable;
    }
}

