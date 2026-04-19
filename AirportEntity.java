package com.usams.api.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.usams.api.Service.EnrollService;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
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
@Table(name = "airports")
public class AirportEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String shortName;

    @ManyToOne
    private CountryEntity country;

    @ManyToOne
    private ServiceEntity service;

    // @OneToOne(mappedBy = "airport")
    // @JsonIgnore
    // private EnrollServiceEntity enrollServiceEntity;
}
