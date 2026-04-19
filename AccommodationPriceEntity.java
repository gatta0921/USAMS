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
// @Table(name = "accommodation_prices")
@Table(name = "accommodation_prices", uniqueConstraints = @UniqueConstraint(columnNames = {
        "accommodation_category_id",
        "accommodation_room_type_id" }))
public class AccommodationPriceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    private AccommodationCategoryEntity accommodationCategory;

    @ManyToOne
    private AccommodationRoomTypeEntity accommodationRoomType;

    // @OneToOne(mappedBy = "accommodationPrice") Specificationで使用するためにmappedByを使わない
    @OneToOne
    @JsonIgnore
    @JoinTable(name = "service_accommodation_price", joinColumns = @JoinColumn(name = "accommodation_price_id"), inverseJoinColumns = @JoinColumn(name = "service_id")) // Specificationで使用するために追加
    private ServiceEntity service;

    @OneToOne(orphanRemoval = true)
    // @OneToOne
    @JsonIgnore
    @JoinTable(name = "service_item_accommodation_price", joinColumns = @JoinColumn(name = "accommodation_price_id"), inverseJoinColumns = @JoinColumn(name = "service_item_id")) // Specificationで使用するために追加
    private ServiceItemEntity serviceItem;

}
