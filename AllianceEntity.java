package com.usams.api.Entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
// @Table(name = "alliances")
// @SQLRestriction("status = true")
@Table(name = "alliances", uniqueConstraints = @UniqueConstraint(columnNames = { "school_company_id",
        "agency_company_id" }))
public class AllianceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private LocalDate startDate;
    private LocalDate endDate;

    @ManyToOne
    private CountryEntity market;

    @ManyToOne
    private CompanyEntity requestCompany;
    @ManyToOne
    private CompanyEntity receiveCompany;

    @ManyToOne
    private CompanyEntity schoolCompany;

    @ManyToOne
    private CompanyEntity agencyCompany;

    @OneToMany(mappedBy = "alliance")
    private List<ComissionEntity> comissions;

    @ManyToOne
    private InvoiceIssueTypeEntity invoiceIssueType;

    private Boolean status;

    private Boolean updateRequestBoolean;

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
