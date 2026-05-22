package com.example.bai5.service;

import com.example.bai5.dto.PlaceOrderRequest;
import com.example.bai5.entity.StockOrder;
import com.example.bai5.exception.InvalidOrderException;
import com.example.bai5.exception.MarginViolationException;
import com.example.bai5.repository.StockOrderRepository;
import org.springframework.stereotype.Service;

// Core Service chứa logic lõi của hệ thống giao dịch
// Chỉ được chạy AFTER khi vượt qua các Aspect khác
@Service
public class PlaceOrderService {

    private final StockOrderRepository stockOrderRepository;

    // Giá tham chiếu chuẩn
    private static final Double REFERENCE_PRICE = 100.0;

    // Tỷ lệ chênh lệch giá tối đa cho phép (7%)
    private static final Double MAX_MARGIN_PERCENTAGE = 0.07;

    // Bội số tối thiểu cho số lượng lệnh (phải là bội số 100)
    private static final Integer LOT_SIZE = 100;

    public PlaceOrderService(StockOrderRepository stockOrderRepository) {
        this.stockOrderRepository = stockOrderRepository;
    }

    /**
     * Phương thức chính để đặt lệnh giao dịch
     * Tham số:
     *   - request: Thông tin lệnh giao dịch từ client
     *   - username: Tên người dùng từ header X-User
     * Trả về: Object StockOrder đã được lưu vào database
     *
     * Luồng hoạt động:
     * 1. Kiểm tra format mã chứng khoán (phải là 3 ký tự viết hoa)
     * 2. Kiểm tra quantity có phải bội số 100 không
     * 3. Kiểm tra giá có lệch quá 7% so với giá tham chiếu không
     * 4. Nếu vượt qua tất cả, lưu lệnh vào database
     */
    public StockOrder placeOrder(PlaceOrderRequest request, String username) {
        System.out.println("\n=== CORE BUSINESS LOGIC (PlaceOrderService) ===");

        // Kiểm tra format mã chứng khoán (phải dài 3 ký tự và viết hoa)
        validateStockCode(request.getStockCode());

        // Kiểm tra quantity có phải bội số 100 không
        validateQuantity(request.getQuantity());

        // Kiểm tra giá có lệch quá 7% so với giá tham chiếu không
        validateMargin(request.getPrice());

        // Tạo object StockOrder mới
        StockOrder order = new StockOrder(
            request.getStockCode().toUpperCase(),
            request.getQuantity(),
            request.getPrice(),
            request.getOrderType().toUpperCase(),
            username
        );

        // Lưu vào database
        StockOrder savedOrder = stockOrderRepository.save(order);

        System.out.println("✓ Lệnh giao dịch đã được lưu thành công");
        System.out.println("ID lệnh: " + savedOrder.getId());
        System.out.println("==============================================\n");

        return savedOrder;
    }

    /**
     * Kiểm tra format mã chứng khoán
     * Yêu cầu: 3 ký tự, viết hoa, chỉ chứa chữ cái
     */
    private void validateStockCode(String stockCode) {
        if (stockCode == null || stockCode.length() != 3) {
            throw new InvalidOrderException("Mã chứng khoán phải có đúng 3 ký tự!");
        }
        if (!stockCode.matches("[A-Z]{3}")) {
            throw new InvalidOrderException("Mã chứng khoán phải là 3 ký tự viết hoa (VD: VNM)!");
        }
    }

    /**
     * Kiểm tra số lượng có phải bội số 100 không
     */
    private void validateQuantity(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new InvalidOrderException("Số lượng phải lớn hơn 0!");
        }
        if (quantity % LOT_SIZE != 0) {
            throw new InvalidOrderException("Số lượng phải là bội số 100 (VD: 100, 200, 300, ...)!");
        }
    }

    /**
     * Kiểm tra giá có lệch quá 7% so với giá tham chiếu não
     * Công thức: |price - REFERENCE_PRICE| / REFERENCE_PRICE <= 7%
     */
    private void validateMargin(Double price) {
        if (price == null || price <= 0) {
            throw new InvalidOrderException("Giá phải lớn hơn 0!");
        }

        // Tính tỷ lệ chênh lệch
        Double priceDeviation = Math.abs(price - REFERENCE_PRICE) / REFERENCE_PRICE;

        if (priceDeviation > MAX_MARGIN_PERCENTAGE) {
            Double maxAllowedPrice = REFERENCE_PRICE * (1 + MAX_MARGIN_PERCENTAGE);
            Double minAllowedPrice = REFERENCE_PRICE * (1 - MAX_MARGIN_PERCENTAGE);

            throw new MarginViolationException(
                "Giá lệch quá 7% so với giá tham chiếu " + REFERENCE_PRICE + ". " +
                "Giá được phép từ " + minAllowedPrice + " đến " + maxAllowedPrice
            );
        }
    }
}

