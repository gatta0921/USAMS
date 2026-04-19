package com.usams.api.Entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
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
// @Table(name = "comissions")
@Table(name = "comissions", uniqueConstraints = @UniqueConstraint(columnNames = { "alliance_id",
        "service_item_id" }))
public class ComissionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    private AllianceEntity alliance;

    private BigDecimal percentage;

    // @ManyToOne
    // private ServiceItemCategoryEntity serviceItemCategory;

    @ManyToOne
    private ServiceItemEntity serviceItem;

    // @ManyToOne
    // private ServiceItemEntity serviceItem;
    @OneToMany(mappedBy = "comission", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ComissionServiceItemEntity> comissionServiceItems;
}
