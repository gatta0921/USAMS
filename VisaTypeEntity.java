package com.usams.api.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "visa_types")
public class VisaTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    // @ManyToMany(mappedBy = "visaTypes")
    // private List<VisaTypeGroupEntity> visaTypeGroups;
    @OneToMany(mappedBy = "visaType")
    private List<VisaTypeGroupVisaTypeEntity> visaTypeGroupVisaTypes;

}
