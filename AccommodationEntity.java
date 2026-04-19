package com.usams.api.Entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "accommodations")
// @SQLRestriction("status = true")
public class AccommodationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    private String description;
    private String phoneNumber;
    private String address;

    @ManyToOne
    private AccommodationTypeEntity accommodationType;

    // accommodation.setAccommodationRooms()とする場合はCascadeTypeとorphanRemovalをつける
    @OneToMany(mappedBy = "accommodation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AccommodationRoomEntity> accommodationRooms;

    // @ManyToMany
    // @JoinTable(name = "accommodation_accommodation_categories", joinColumns =
    // @JoinColumn(name = "accommodation_id"), inverseJoinColumns = @JoinColumn(name
    // = "accommodation_category_id"))
    // private List<AccommodationCategoryEntity> accommodationCategories;
    @OneToMany(mappedBy = "accommodation")
    private List<AccommodationAccommodationCategoryEntity> accommodationAccommodationCategories;

    // @ManyToMany(mappedBy = "accommodations")
    // private List<BranchEntity> branches;
    @OneToMany(mappedBy = "accommodation")
    private List<AccommodationBranchEntity> accommodationBranches;

    private Boolean isPet;
    private Boolean isChild;
    private String petDescription;
    private String childDescription;

    // @ManyToMany
    // @JoinTable(name = "accommodation_filename", joinColumns = @JoinColumn(name =
    // "accommodation_id"), inverseJoinColumns = @JoinColumn(name = "filename_id"))
    // private List<FilenameEntity> filenames;
    @OneToMany(mappedBy = "accommodation")
    private List<AccommodationFilenameEntity> accommodationFilenames;

    // public List<String> getDirectFilenames() {
    // List<String> directFilenames = new ArrayList<>();
    // for (FilenameEntity filenameEntity : filenames) {

    // directFilenames.add(filenameEntity.getName());
    // }

    // return directFilenames;
    // }

    private Boolean status;
    @ManyToOne
    private CompanyEntity company;

    private Long createdAt;
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now().getEpochSecond();
        updatedAt = createdAt;

        // レコード作成時にnullの場合はfalseを入れる処理
        if (isPet == null) {
            isPet = false;
        }
        if (isChild == null) {
            isChild = false;
        }
        if (petDescription == null) {
            petDescription = "";
        }
        if (childDescription == null) {
            childDescription = "";
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now().getEpochSecond();
    }
}
