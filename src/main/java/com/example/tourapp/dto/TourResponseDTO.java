package com.example.tourapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TourResponseDTO {
    private Long id;
    private String tourName;
    private String location;
    private String type;
    private String description;
    private BigDecimal price;
    private Integer durationDays;
    private Integer maxPeople;
}
