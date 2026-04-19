package com.usams.api.Entity;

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
@Table(name = "age_conditions")
public class AgeConditionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    private Integer minAge;
    private Integer maxAge;

    // @OneToMany
    // private List<ServiceEntity> services;

    // @OneToMany
    // private List<ServiceItem> serviceItems;

    @ManyToOne
    private CompanyEntity company;
}