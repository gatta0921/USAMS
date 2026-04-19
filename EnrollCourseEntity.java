package com.usams.api.Entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import com.usams.api.Interface.PeriodInterface;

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
@Table(name = "enroll_courses")
// public class EnrollCourseEntity {
public class EnrollCourseEntity implements PeriodInterface {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    private EnrollEntity enroll;

    @ManyToOne
    private ServiceItemEntity course;

    @OneToMany(mappedBy = "enrollCourse", cascade = CascadeType.ALL, orphanRemoval = true)
    // @OneToMany(mappedBy = "enrollCourse")
    private List<EnrollAccommodationEntity> enrollAccommodations;

    private LocalDate startDate;
    private LocalDate endDate;

    @OneToMany(mappedBy = "enrollCourse")
    private List<EnrollCourseLessonEntity> enrollCourseLessons;

    // @OneToOne
    // @JoinTable(name = "enroll_course_invoice_structure", joinColumns =
    // @JoinColumn(name = "enroll_course_id"), inverseJoinColumns = @JoinColumn(name
    // = "invoice_structure_id"))
    // private InvoiceStructureEntity invoiceStructure;

    @OneToMany(mappedBy = "enrollCourse")
    // @OneToMany(mappedBy = "enrollCourse", cascade = CascadeType.ALL,
    // orphanRemoval = true)
    private List<EnrollCourseInvoiceStructureEntity> enrollCourseInvoiceStructures;

    private Long createdAt;
    private Long updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now().getEpochSecond();
        updatedAt = createdAt;

    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now().getEpochSecond();
    }
}
