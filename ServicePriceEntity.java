package com.usams.api.Entity;

import java.math.BigDecimal;
import java.time.Instant;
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
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "service_prices")
public class ServicePriceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private BigDecimal price;
    private Integer minWeek;
    private Integer maxWeek;

    // @OneToOne
    // @JoinTable(name = "service_price_course_price", joinColumns =
    // @JoinColumn(name = "service_price_id"), inverseJoinColumns = @JoinColumn(name
    // = "course_price_id"))
    // private CoursePriceEntity coursePrice;

    @ManyToOne
    private ServiceEntity service;

    @ManyToOne
    private CompanyEntity company;

    private Long createdAt;
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now().getEpochSecond();
        updatedAt = createdAt;
        if (minWeek == null || minWeek.equals(0)) {
            minWeek = 0;
        }
        if (maxWeek == null || maxWeek.equals(0)) {
            maxWeek = minWeek;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now().getEpochSecond();
    }

    // private String name;
    // private String description;

    // @ManyToOne
    // private PriceTypeEntity priceType;

    // @ManyToOne
    // private ServiceItemEntity serviceItem;

    // @ManyToOne
    // private CurrencyEntity currency;

    // private Boolean status;

    // @ManyToOne
    // private ServiceGroupEntity serviceGroup;
}
