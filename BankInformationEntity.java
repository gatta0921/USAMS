package com.usams.api.Entity;

import java.time.Instant;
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
@Table(name = "bank_informations")
// @SQLRestriction("status = true")
public class BankInformationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    private String swiftCode;
    private String bankBranchCode;
    private String beneficiaryAccountNumber;
    private String beneficiaryName;

    @OneToMany(mappedBy = "bankInformation")
    private List<BankInformationBranchEntity> bankInformationBranch;

    @OneToMany(mappedBy = "bankInformation")
    private List<BankInformationInvoiceTypeEntity> bankInformationInvoiceType;

    @ManyToOne
    private MarketGroupEntity marketGroup;

    @ManyToOne
    private CompanyEntity company;

    private Boolean isProxy;
}
