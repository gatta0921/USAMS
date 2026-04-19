package com.usams.api.Entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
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
@Table(name = "accommodation_rooms")
public class AccommodationRoomEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    @ManyToOne
    private AccommodationRoomTypeEntity accommodationRoomType;

    @OneToMany(mappedBy = "accommodationRoom")
    @OrderBy("orderIndex ASC") // 数字の小さい順
    private List<AccommodationRoomBedEntity> accommodationRoomBeds;

    // @ManyToMany
    // @JoinTable(name = "accommodation_room_gender", joinColumns = @JoinColumn(name
    // = "accommodation_room_id"), inverseJoinColumns = @JoinColumn(name =
    // "gender_id"))
    // private List<GenderEntity> genders;

    @OneToMany(mappedBy = "accommodationRoom")
    private List<AccommodationRoomGenderEntity> accommodationRoomGenders;

    // AccommodationRoomTypeで管理しているので一旦コメントアウト
    // private Boolean sharelable;

    @ManyToOne
    private CompanyEntity company;

    @ManyToOne
    private AccommodationEntity accommodation;

}
