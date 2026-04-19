package com.usams.api.Entity;

import java.util.List;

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
@Table(name = "branches")
public class BranchEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String address;
    private String description;

    @ManyToOne
    private CityEntity city;

    @ManyToOne
    private MarketTypeEntity marketType;
    @ManyToOne
    private CompanyEntity company;

    // @ManyToOne
    // private MarketType branchDirectMarketType;

    // // // 新中間テーブル用 BranchAccommodation
    // @ManyToMany
    // @JoinTable(name = "branch_accommodation", joinColumns = @JoinColumn(name =
    // "branch_id"), inverseJoinColumns = @JoinColumn(name = "accommodation_id"))
    // private List<AccommodationEntity> accommodations;
    @OneToMany(mappedBy = "branch")
    private List<AccommodationBranchEntity> accommodationBranches;

    @OneToMany(mappedBy = "branch")
    private List<ServiceItemBranchEntity> serviceItemBranches;

    @OneToMany(mappedBy = "branch")
    private List<ServiceGroupBranchEntity> serviceGroupBranches;

    @OneToMany(mappedBy = "branch")
    private List<ClassroomEntity> classrooms;

    @OneToMany(mappedBy = "branch")
    private List<TeacherEntity> teachers;
    // // 新中間テーブル用 ServiceBranch
    // @ManyToMany(mappedBy = "branches")
    // private List<ServiceEntity> services;

    // @OneToMany(mappedBy = "branch")
    // private List<TeacherSlot> teacherSlots;

    // @OneToMany(mappedBy = "branch")
    // private List<Classroom> classrooms;

    // @OneToMany(mappedBy = "branch")
    // private List<ClassroomSlot> classroomSlots;

    // @ManyToMany(mappedBy = "branches")
    // private List<BankInformation> bankInformations;

    // // 新中間テーブル用 BranchFacility
    // @ManyToMany
    // @JoinTable(name = "branch_facility", joinColumns = @JoinColumn(name =
    // "branch_id"), inverseJoinColumns = @JoinColumn(name = "facility_id"))
    // private List<Facility> facilities;

    // // // 新中間テーブル用 BranchServiceItem
    // @ManyToMany
    // @JoinTable(name = "branch_service_item", joinColumns = @JoinColumn(name =
    // "branch_id"), inverseJoinColumns = @JoinColumn(name = "service_item_id"))
    // private List<ServiceItem> serviceItems;

    private Boolean isProxy;

    @PrePersist
    protected void onCreate() {
        // createdAt = Instant.now().getEpochSecond();
        // updatedAt = createdAt;

        // レコード作成時にnullの場合はfalseを入れる処理
        if (isProxy == null) {
            isProxy = false;
        }

    }
}
