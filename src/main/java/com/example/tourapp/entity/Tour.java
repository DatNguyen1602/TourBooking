package com.example.tourapp.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tours")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Tour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "partner_id", nullable = false)
    Partner partner;

    @Column(nullable = false, length = 200)
    String tourName;

    @Column(nullable = false, length = 150)
    String location;

    @Column(length = 50)
    String type;

    @Column(columnDefinition = "text")
    String description;

    @Column(nullable = false, precision = 12, scale = 2)
    BigDecimal price;

    @Column(columnDefinition = "decimal(5,2) default 0")
    BigDecimal discount;

    @Column(nullable = false)
    Integer durationDays;

    LocalDate startDate;
    LocalDate endDate;

    Integer maxPeople;

    @Column(length = 20)
    String status = "ACTIVE";

    LocalDateTime createdAt;

    @OneToMany(mappedBy = "tour")
    List<TourImage> images;

    @OneToMany(mappedBy = "tour")
    List<Itinerary> itineraries;

    @OneToMany(mappedBy = "tour")
    List<Review> reviews;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
