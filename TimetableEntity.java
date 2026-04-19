package com.usams.api.Entity;

import java.time.DayOfWeek;
import java.time.LocalTime;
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
@Table(name = "timetables")
public class TimetableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    // private String name;

    private LocalTime startTime;
    private LocalTime endTime;

    @ManyToOne
    private LessonTypeEntity lessonType;

    private Integer numberOfWeeks;
    private DayOfWeek dayOfWeek;

    @OneToMany(mappedBy = "timetable")
    private List<TimetableSubjectEntity> timetableSubjects;

    // @OneToMany(mappedBy = "timetable")
    // private List<TimetableDayOfWeekEntity> timetableDayOfWeeks;

    // @OneToMany(mappedBy = "timetable")
    // private List<TimetableNumberOfWeekEntity> timetableNumberOfWeeks;

    @ManyToOne
    private TimetableGroupEntity timetableGroup;

    // @ManyToOne
    // private CompanyEntity company;
}