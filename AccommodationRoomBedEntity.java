package com.usams.api.Entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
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
@Table(name = "accommodation_room_beds")
public class AccommodationRoomBedEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    @ManyToOne
    private AccommodationRoomEntity accommodationRoom;

    private Integer orderIndex;

    // 旧EnrollAccommodation→AccommodationReservation
    // →AccommodationReservationではAccommodationCategory(複数のうちどれで申し込みされたかを特定するため)+AccommodationRoomBedを保存する

    // 旧ClosedAccommodationRoomBed
    // →ClosedAccommodationRoomBed
}
