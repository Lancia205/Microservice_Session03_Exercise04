package com.example.bai4.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDTO {

    private Long id;
    private Long customerId;
    private Long productId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
}
