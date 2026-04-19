package com.usams.api.Entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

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
@Table(name = "enrolls")
public class EnrollEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    private BranchEntity school;

    @ManyToOne
    private EnrollStatusEntity enrollStatus;

    @ManyToOne
    private VisaTypeEntity visaType;

    @ManyToOne
    private StudentEntity student;

    @ManyToOne
    private AllianceEntity alliance;

    @OneToMany(mappedBy = "enroll")
    private List<EnrollCourseEntity> enrollCourses;

    @OneToMany(mappedBy = "enroll")
    private List<EnrollServiceEntity> enrollServices;

    @OneToMany(mappedBy = "enroll")
    private List<InvoiceEntity> invoices;

    private Boolean status;

    @ManyToOne
    private CompanyEntity registerdCompany;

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
