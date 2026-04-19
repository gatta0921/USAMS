package com.usams.api.Entity;

import java.util.List;

import com.usams.api.Interface.ApplicableInterface;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "accommodation_categories")
// public class AccommodationCategoryEntity {
public class AccommodationCategoryEntity implements ApplicableInterface {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String description;

    private Boolean isProxy;

    private Boolean isWalkin;

    // @ManyToMany(mappedBy = "accommodationCategories")
    // private List<AccommodationEntity> accommodations;
    @OneToMany(mappedBy = "accommodationCategory")
    private List<AccommodationAccommodationCategoryEntity> accommodationAccommodationCategories;

    @OneToMany(mappedBy = "accommodationCategory")
    private List<AccommodationCategoryAccommodationCategoryOptionEntity> accommodationCategoryAccommodationCategoryOptions;

    @ManyToOne
    private AgeConditionEntity ageCondition;

    @ManyToOne
    private WeekConditionEntity weekCondition;

    @ManyToOne
    private MarketGroupEntity marketGroup;

    @ManyToOne
    private VisaTypeGroupEntity visaTypeGroup;

    @ManyToOne
    private CompanyEntity company;
}
