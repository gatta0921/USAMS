package com.usams.api.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
import jakarta.persistence.OrderBy;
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
@Table(name = "services")
public class ServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String description;

    // @ManyToOne
    // private PriceTypeEntity priceType;

    @ManyToOne
    private CurrencyEntity currency;

    @ManyToOne
    private ServiceItemEntity serviceItem;

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceBranchEntity> serviceBranches;

    @ManyToOne
    private ServiceGroupEntity serviceGroup;

    @OneToOne
    @JoinTable(name = "service_course_price", joinColumns = @JoinColumn(name = "service_id"), inverseJoinColumns = @JoinColumn(name = "course_price_id"))
    private CoursePriceEntity coursePrice;

    @OneToOne
    @JoinTable(name = "service_accommodation_price", joinColumns = @JoinColumn(name = "service_id"), inverseJoinColumns = @JoinColumn(name = "accommodation_price_id"))
    private AccommodationPriceEntity accommodationPrice;

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("minWeek ASC") // 数字の小さい順
    private List<ServicePriceEntity> servicePrices;

    @OneToMany(mappedBy = "service")
    private List<ServiceAirportEntity> serviceAirports;

    @ManyToOne
    private CompanyEntity company;

}
