package com.usams.api.Entity;

import java.util.List;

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
@Table(name = "accommodation_category_options")
public class AccommodationCategoryOptionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    // private String name;

    @OneToMany(mappedBy = "accommodationCategoryOption")
    private List<AccommodationCategoryAccommodationCategoryOptionEntity> accommodationCategoryAccommodationCategoryOptions;

    @ManyToOne
    private ServiceItemEntity serviceItem;

}
