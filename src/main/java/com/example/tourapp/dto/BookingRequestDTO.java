package com.example.tourapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDTO {

        @NotNull
        private Long userId;

        @NotNull
        private Long tourId;

        @NotNull
        private LocalDate startDate;

        @NotNull
        @Positive
        private BigDecimal totalPrice;

        private String paymentStatus;   // PENDING / PAID
        private String bookingStatus;   // PENDING / CONFIRMED / CANCELED

}
