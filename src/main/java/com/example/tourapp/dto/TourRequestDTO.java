package com.example.tourapp.dto;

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
public class TourRequestDTO {
    private Long partnerId;
    private String tourName;
    private String location;
    private String type;
    private String description;
    private BigDecimal price;
    private Integer durationDays;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer maxPeople;
}
