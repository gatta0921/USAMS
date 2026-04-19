package com.usams.api.Entity;

import java.time.Instant;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.usams.api.Service.EnrollService;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "enroll_service_periods")
public class EnrollServicePeriodEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    // @ManyToOne
    @OneToOne
    @JsonIgnore
    private EnrollServiceEntity enrollService;

    private LocalDate startDate;
    private LocalDate endDate;

}
