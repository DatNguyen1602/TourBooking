package com.example.tourapp.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "itineraries")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Itinerary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "tour_id", nullable = false)
    Tour tour;

    @Column(nullable = false)
    Integer dayNumber;

    @Column(nullable = false, columnDefinition = "text")
    String activity;

    @Column(length = 255)
    String mealInfo;

    @Column(length = 100)
    String guideName;
}
