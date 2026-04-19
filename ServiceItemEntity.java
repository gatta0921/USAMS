package com.usams.api.Entity;

import java.time.Instant;
import java.util.List;

import org.hibernate.annotations.Cascade;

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
@Table(name = "service_items")
// public class ServiceItemEntity {
public class ServiceItemEntity implements ApplicableInterface {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String description;

    @ManyToOne
    private PriceTypeEntity priceType;

    @ManyToOne
    private ServiceItemCategoryEntity serviceItemCategory;

    @ManyToOne
    private WeekConditionEntity weekCondition;

    @ManyToOne
    private AgeConditionEntity ageCondition;

    @ManyToOne
    private MarketGroupEntity marketGroup;

    @ManyToOne
    private VisaTypeGroupEntity visaTypeGroup;

    @OneToOne
    @JoinTable(name = "service_item_course", joinColumns = @JoinColumn(name = "service_item_id"), inverseJoinColumns = @JoinColumn(name = "course_id"))
    private CourseEntity course;

    @OneToMany(mappedBy = "serviceItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceItemBranchEntity> serviceItemBranches;

    @OneToMany(mappedBy = "serviceItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ComissionServiceItemEntity> comissionServiceItems;

    @OneToMany(mappedBy = "serviceItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceEntity> services;
    @OneToMany(mappedBy = "serviceItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceItemServiceEntity> serviceItemServices;

    @OneToMany(mappedBy = "serviceItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceItemAirportEntity> serviceItemAirports;

    // @OneToMany(mappedBy = "serviceItem", cascade = CascadeType.ALL, orphanRemoval
    // = true)
    // private List<CourseOptionEntity> courseOptions;
    // @OneToOne
    // @JoinColumn(name = "service_item_id") // 外部キーがどちらにあるかに注意
    @OneToOne(mappedBy = "serviceItem", cascade = CascadeType.ALL)
    private CourseOptionEntity courseOption;

    @OneToOne
    @JoinTable(name = "service_item_accommodation_price", joinColumns = @JoinColumn(name = "service_item_id"), inverseJoinColumns = @JoinColumn(name = "accommodation_price_id"))
    private AccommodationPriceEntity accommodationPrice;

    @OneToOne(mappedBy = "serviceItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private ServiceItemAccommodationCategoryAccommodationRoomTypeEntity ServiceItemAccommodationCategoryAccommodationRoomType;

    private Boolean isEnrollRequire;
    private Boolean isShowOption;

    private Boolean status;
    @ManyToOne
    private CompanyEntity company;

    private Long createdAt;
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now().getEpochSecond();
        updatedAt = createdAt;
        if (isEnrollRequire == null) {
            isEnrollRequire = false;
        }
        if (isShowOption == null) {
            isShowOption = false;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now().getEpochSecond();
    }

}
