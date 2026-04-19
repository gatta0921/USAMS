package com.usams.api.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.usams.api.Interface.ApplicableInterface;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
@Table(name = "service_groups", uniqueConstraints = @UniqueConstraint(columnNames = {
        "service_item_id",
        "age_condition_id",
        "week_condition_id",
        "markeet_group_id",
        "visa_type_group_id",
// "currency_id",
}))
// public class ServiceGroupEntity {
public class ServiceGroupEntity implements ApplicableInterface {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    // @ManyToOne
    // private ServiceItemEntity serviceItem;

    @ManyToOne
    private WeekConditionEntity weekCondition;

    @ManyToOne
    private AgeConditionEntity ageCondition;

    @ManyToOne
    private MarketGroupEntity marketGroup;

    @ManyToOne
    private VisaTypeGroupEntity visaTypeGroup;

    @OneToMany(mappedBy = "serviceGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceGroupBranchEntity> serviceGroupBranches;

    // @OneToOne(mappedBy = "serviceGroup")
    // @JsonIgnore
    // private ServiceEntity service;
    @OneToMany(mappedBy = "serviceGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceEntity> services;
    // @OneToMany(mappedBy = "serviceGroup", cascade = CascadeType.ALL,
    // orphanRemoval = true)
    // private List<ServiceGroupServiceEntity> serviceGroupServices;

    @ManyToOne
    private CompanyEntity company;

    // @OneToMany(mappedBy = "serviceGroup", cascade = CascadeType.ALL,
    // orphanRemoval = true)
    // private List<ServicePriceEntity> services;

    // @ManyToOne
    // private PriceTypeEntity priceType;

    // @ManyToOne
    // private CurrencyEntity currency;

}
