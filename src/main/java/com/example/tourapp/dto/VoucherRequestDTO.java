package com.example.tourapp.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VoucherRequestDTO {
    @NotBlank
    private String code;

    private String description;

    @DecimalMin("0.0")
    private BigDecimal discountPercent;

    @DecimalMin("0.0")
    private BigDecimal minAmount;

    @DecimalMin("0.0")
    private BigDecimal maxDiscount;

    @NotNull
    private LocalDate expiryDate;
}
