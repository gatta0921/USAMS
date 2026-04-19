package com.usams.api.Entity;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "service_item_accommodation_category_accommodation_room_type", uniqueConstraints = @UniqueConstraint(columnNames = {
        "service_item",
        "accommodation_category_id",
        "accommodation_room_type_id" }))
public class ServiceItemAccommodationCategoryAccommodationRoomTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @OneToOne
    @JsonIgnore
    private ServiceItemEntity serviceItem;

    @ManyToOne
    private AccommodationCategoryEntity accommodationCategory;

    @ManyToOne
    private AccommodationRoomTypeEntity accommodationRoomType;

}
