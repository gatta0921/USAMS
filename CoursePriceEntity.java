package com.usams.api.Entity;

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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "course_prices")
public class CoursePriceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    // @ManyToOne
    // private TuitionFeeTypeEntity tuitionFeeType;

    @ManyToOne
    private AccommodationCategoryEntity accommodationCategory;

    @ManyToOne
    private AccommodationRoomTypeEntity accommodationRoomType;

    // @OneToOne(mappedBy = "coursePrice") // Specificationで使用するためにmappedByを使わない
    @OneToOne
    @JsonIgnore
    @JoinTable(name = "service_course_price", joinColumns = @JoinColumn(name = "course_price_id"), inverseJoinColumns = @JoinColumn(name = "service_id")) // Specificationで使用するために追加
    private ServiceEntity service;

    // // @OneToOne(mappedBy = "coursePrice") // Specificationで使用するためにmappedByを使わない
    // @OneToOne
    // @JsonIgnore
    // @JoinTable(name = "service_price_course_price", joinColumns =
    // @JoinColumn(name = "course_price_id"), inverseJoinColumns = @JoinColumn(name
    // = "service_price_id")) // Specificationで使用するために追加
    // private ServicePriceEntity servicePrice;

}
