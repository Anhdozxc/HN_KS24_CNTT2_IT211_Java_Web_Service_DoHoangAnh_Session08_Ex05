package com.example.bai5.repository;

import com.example.bai5.entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repository để quản lý dữ liệu lệnh giao dịch từ database
@Repository
public interface StockOrderRepository extends JpaRepository<StockOrder, Long> {
}

