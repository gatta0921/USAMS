package com.usams.api.Entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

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
// @Table(name = "invoices")
@Table(name = "invoices", uniqueConstraints = @UniqueConstraint(columnNames = {
        "enroll_id",
        "currency_id" }))
public class InvoiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    private InvoiceStatusEntity invoiceStatus;

    @ManyToOne
    private InvoiceTypeEntity invoiceType;

    @ManyToOne
    private UserTypeEntity issuedUserType;

    @ManyToOne
    private UserTypeEntity receivedUserType;

    @ManyToOne
    private CompanyEntity issuedCompany;

    @OneToOne
    private InvoiceReceivedCompanyEntity invoiceReceivedCompany;

    @ManyToOne
    private BankInformationEntity bankInformation;

    @ManyToOne
    private EnrollEntity enroll;

    @OneToMany(mappedBy = "invoice")
    private List<InvoiceInvoiceStructureEntity> invoiceInvoiceStructures;

    private LocalDate dueDate;

    private BigDecimal netAmount;
    private BigDecimal comissionAmount;
    private BigDecimal grossAmount;

    @ManyToOne
    private CurrencyEntity currency;

    private String remarks;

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
