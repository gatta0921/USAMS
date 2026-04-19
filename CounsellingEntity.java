package com.usams.api.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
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
@Table(name = "counsellings")
public class CounsellingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    @Column(columnDefinition = "TEXT") // MySQL などで TEXT 型を明示
    private String content;
    @OneToMany(mappedBy = "counselling", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CounsellingStructureEntity> counsellingStructures;

    @OneToMany(mappedBy = "counselling")
    private List<CounsellingCountryEntity> counsellingCountries;

    @OneToMany(mappedBy = "counselling")
    private List<CounsellingVisaTypeEntity> counsellingVisaTypes;

    @OneToMany(mappedBy = "counselling")
    private List<CounsellingCourseCategoryEntity> counsellingCourseCategories;

    @ManyToOne
    private StudentEntity student;

    @ManyToOne
    private CompanyEntity company;
}
