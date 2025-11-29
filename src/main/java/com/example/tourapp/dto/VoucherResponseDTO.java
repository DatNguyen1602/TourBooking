package com.example.tourapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VoucherResponseDTO {
    private Long id;
    private String code;
    private String description;
    private BigDecimal discountPercent;
    private BigDecimal minAmount;
    private BigDecimal maxDiscount;
    private LocalDate expiryDate;
    private LocalDateTime createdAt;
}
