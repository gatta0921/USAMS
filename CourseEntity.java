package com.usams.api.Entity;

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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "courses")
// @SQLRestriction("status = true")
public class CourseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String registerId;

    private Number capacity;

    @ManyToOne
    private CourseTypeEntity courseType;

    @ManyToOne
    private TuitionFeeTypeEntity tuitionFeeType;

    @ManyToOne
    private EnrollableDayTypeEntity enrollableDayType;

    @ManyToOne
    private CommunicationLevelGroupEntity communicationLevelGroup;

    @OneToMany(mappedBy = "course") // mappedByがないと自動で中間テーブルが作成される
    private List<CourseEnrollableSpecificDayEntity> courseEnrollableSpecificDays;

    @OneToMany(mappedBy = "course") // mappedByがないと自動で中間テーブルが作成される
    private List<CourseEnrollableSpecificPeriodEntity> courseEnrollableSpecificPeriods;

    @OneToMany(mappedBy = "course")
    private List<CourseTimetableGroupEntity> courseTimetableGroups;

    @OneToOne(mappedBy = "course")
    @JsonIgnore
    private ServiceItemEntity serviceItem;
    // @OneToOne(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval =
    // true)
    // private ServiceItemEntity serviceItem;

    @OneToMany(mappedBy = "course")
    private List<CourseCourseOptionEntity> courseCourseOptions;

    private Boolean isAutoLessonAssign;

    private Boolean isLimitByMarket;

    @ManyToOne
    private CompanyEntity company;

    private Long createdAt;
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now().getEpochSecond();
        updatedAt = createdAt;

        // レコード作成時にnullの場合はfalseを入れる処理
        if (isAutoLessonAssign == null) {
            isAutoLessonAssign = false;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now().getEpochSecond();
    }
}
