package com.usams.api.Entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "enroll_accommodations")
public class EnrollAccommodationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    private AccommodationCategoryEntity accommodationCategory;

    @ManyToOne
    private AccommodationRoomTypeEntity accommodationRoomType;

    @ManyToOne
    private EnrollCourseEntity enrollCourse;

    private LocalDate startDate;
    private LocalDate endDate;

    @OneToOne
    @JoinTable(name = "enroll_accommodation_accommodation_room_bed_reservation", joinColumns = @JoinColumn(name = "enroll_accommodation_id"), inverseJoinColumns = @JoinColumn(name = "accommodation_room_bed_reservation_id"))
    private AccommodationRoomBedReservationEntity accommodationRoomBedReservation;
    // @OneToMany
    // List<AccommdoationRoomBedReservationEntity> accommodationRoomBedReservations

    private Long createdAt;
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now().getEpochSecond();
        updatedAt = createdAt;

    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now().getEpochSecond();
    }
}
