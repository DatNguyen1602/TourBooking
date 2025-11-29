package com.example.tourapp.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "vouchers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Voucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, unique = true, length = 50)
    String code;

    @Column(length = 255)
    String description;

    BigDecimal discountPercent;

    @Column(precision = 10, scale = 2)
    BigDecimal minAmount;

    @Column(precision = 10, scale = 2)
    BigDecimal maxDiscount;

    LocalDate expiryDate;

    LocalDateTime createdAt;

    @OneToMany(mappedBy = "voucher")
    List<UserVoucher> userVouchers;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
