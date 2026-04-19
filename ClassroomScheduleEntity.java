package com.usams.api.Entity;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Table(name = "classroom_schedules")
public class ClassroomScheduleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    private ClassroomEntity classroom;

    @ManyToOne
    private ClassroomScheduleTypeEntity classroomScheduleType;

    @OneToOne(mappedBy = "classroomSchedule")
    @JsonIgnore
    private LessonEntity lesson;

    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    private Long createdAt;
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now().getEpochSecond();
        updatedAt = createdAt;

        // // レコード作成時にnullの場合はfalseを入れる処理
        // if (isPet == null) {
        // isPet = false;
        // }
        // if (isChild == null) {
        // isChild = false;
        // }
        // if (petDescription == null) {
        // petDescription = "";
        // }
        // if (childDescription == null) {
        // childDescription = "";
        // }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now().getEpochSecond();
    }
}
