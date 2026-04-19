package com.usams.api.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "course_options")
// @Table(name = "course_options", uniqueConstraints =
// @UniqueConstraint(columnNames = { "service_item_id" }))
public class CourseOptionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    // private String name;

    @OneToMany(mappedBy = "courseOption")
    private List<CourseCourseOptionEntity> courseCourseOptions;

    @OneToOne // OneToOneでエラーが出たら@UniqueConstraintを使用する
    @JsonIgnore
    // @ManyToOne
    private ServiceItemEntity serviceItem;

    @ManyToOne
    private CompanyEntity company;

}
