package com.example.bai4.service;

import com.example.bai4.dto.OrderRequestDTO;
import com.example.bai4.dto.OrderResponseDTO;
import com.example.bai4.entity.Order;
import com.example.bai4.exception.OrderPersistenceException;
import com.example.bai4.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    // Giả lập giá lấy từ Product Service
    private static final BigDecimal PRODUCT_PRICE =
            new BigDecimal("1000000");

    // Tạo đơn hàng
    public OrderResponseDTO create(OrderRequestDTO request) {

        // Tính tổng tiền = giá sản phẩm * số lượng
        BigDecimal totalAmount = PRODUCT_PRICE.multiply(
                BigDecimal.valueOf(request.getQuantity())
        );

        Order order = Order.builder()
                .customerId(request.getCustomerId())
                .productId(request.getProductId())
                .orderDate(LocalDateTime.now())
                .totalAmount(totalAmount)
                .build();

        try {
            Order savedOrder = orderRepository.saveAndFlush(order);
            return convertToResponse(savedOrder);

        } catch (DataAccessException ex) {
            throw new OrderPersistenceException(
                    "Failed to save order to database", ex
            );
        }
    }

    // Lấy đơn hàng theo ID
    public OrderResponseDTO getById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new java.util.NoSuchElementException(
                                "Order not found with id: " + id
                        ));

        return convertToResponse(order);
    }

    // Chuyển Entity thành Response DTO
    private OrderResponseDTO convertToResponse(Order order) {

        return OrderResponseDTO.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .productId(order.getProductId())
                .orderDate(order.getOrderDate())
                .totalAmount(order.getTotalAmount())
                .build();
    }
}
