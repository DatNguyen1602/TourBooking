package com.example.tourapp.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @ManyToOne
    @JoinColumn(name = "tour_id", nullable = false)
    Tour tour;

    LocalDateTime bookingDate;

    @Column(nullable = false)
    LocalDate startDate;

    @Column(nullable = false, precision = 12, scale = 2)
    BigDecimal totalPrice;

    @Column(length = 20)
    String paymentStatus = "PENDING";

    @Column(length = 20)
    String bookingStatus = "PENDING";

    @OneToOne(mappedBy = "booking", cascade = CascadeType.ALL)
    Payment payment;

    @OneToMany(mappedBy = "booking")
    List<Review> reviews;

    @PrePersist
    protected void onCreate() {
        bookingDate = LocalDateTime.now();
    }
}
