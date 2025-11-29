package com.example.tourapp.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "partners")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Partner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @Column(nullable = false, length = 150)
    String companyName;

    @Column(length = 50)
    String taxCode;

    @Column(length = 255)
    String address;

    @Column(columnDefinition = "text")
    String description;

    @Column(length = 20)
    String verified = "PENDING";

    LocalDateTime createdAt;

    @OneToMany(mappedBy = "partner")
    List<Tour> tours;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
