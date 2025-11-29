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
public class BookingResponseDTO {
    private Long id;
    private Long userId;
    private Long tourId;
    private LocalDateTime bookingDate;
    private LocalDate startDate;
    private BigDecimal totalPrice;
    private String paymentStatus;
    private String bookingStatus;
}

