package com.example.bai4.controller;

import com.example.bai4.dto.OrderRequestDTO;
import com.example.bai4.dto.OrderResponseDTO;
import com.example.bai4.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // POST: Tạo đơn hàng
    @PostMapping
    public ResponseEntity<OrderResponseDTO> create(
            @Valid @RequestBody OrderRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.create(request));
    }

    // GET: Lấy đơn hàng theo ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(orderService.getById(id));
    }
}
