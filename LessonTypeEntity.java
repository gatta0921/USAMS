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
@Table(name = "lesson_types")
public class LessonTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    private Integer capacity;

    @OneToMany(mappedBy = "lessonType")
    private List<ClassroomLessonTypeEntity> classroomLessonTypes;

    @OneToMany(mappedBy = "lessonType")
    private List<TeacherLessonTypeEntity> teacherLessonTypes;

    @ManyToOne
    private CompanyEntity company;

}
