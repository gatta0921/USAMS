package com.usams.api.Entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import com.usams.api.Interface.PeriodInterface;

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
@Table(name = "enroll_services")
// public class EnrollServiceEntity {
public class EnrollServiceEntity implements PeriodInterface {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    private EnrollEntity enroll;

    @ManyToOne
    private ServiceItemEntity serviceItem;

    // @OneToOne
    // @JoinTable(name = "enroll_service_airport", joinColumns = @JoinColumn(name =
    // "enroll_service_id"), inverseJoinColumns = @JoinColumn(name = "airport_id"))
    // private AirportEntity airport;
    // @ManyToOne
    // private AirportEntity airport;

    private LocalDate startDate;
    private LocalDate endDate;

    @OneToOne
    @JoinTable(name = "enroll_service_accommodation_room_bed_reservation", joinColumns = @JoinColumn(name = "enroll_service_id"), inverseJoinColumns = @JoinColumn(name = "accommodation_room_bed_reservation_id"))
    private AccommodationRoomBedReservationEntity accommodationRoomBedReservation;

    @OneToOne
    @JoinTable(name = "enroll_service_pickup_information", joinColumns = @JoinColumn(name = "enroll_service_id"), inverseJoinColumns = @JoinColumn(name = "pickup_information_id"))
    private PickupInformationEntity pickupInformation;

    // @OneToOne(mappedBy = "enrollService", cascade = CascadeType.ALL,
    // orphanRemoval = true)
    // private InvoiceStructureEnrollServiceEntity invoiceStructureEnrollService;
    @OneToOne
    @JoinTable(name = "enroll_service_invoice_structure", joinColumns = @JoinColumn(name = "enroll_service_id"), inverseJoinColumns = @JoinColumn(name = "invoice_structure_id"))
    private InvoiceStructureEntity invoiceStructure;

    // @OneToOne
    // private EnrollServicePeriodEntity enrollServicePeriod;

    private Long createdAt;
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now().getEpochSecond();
        updatedAt = createdAt;

        if (startDate != null && endDate == null) {
            endDate = startDate;
        }

    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now().getEpochSecond();
    }
}
