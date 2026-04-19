package com.usams.api.Entity;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
@Table(name = "invoice_structures")
public class InvoiceStructureEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    // @ManyToOne
    // private ServiceItemEntity serviceItem;

    @ManyToOne
    private ServiceEntity service;

    private BigDecimal netAmount;
    private BigDecimal comissionAmount;
    private BigDecimal grossAmount;

    @ManyToOne
    private CurrencyEntity currency;

    private String remarks;

    @OneToMany(mappedBy = "invoiceStructure")
    private List<InvoiceInvoiceStructureEntity> invoiceInvoiceStructures;

    // @OneToOne(mappedBy = "invoiceStructure")
    // @JsonIgnore
    // private EnrollCourseEntity enrollCourse;
    @OneToOne(mappedBy = "invoiceStructure")
    @JsonIgnore
    private EnrollCourseInvoiceStructureEntity enrollCourseInvoiceStructure;

    @OneToOne(mappedBy = "invoiceStructure")
    @JsonIgnore
    private EnrollServiceEntity enrollService;

}
