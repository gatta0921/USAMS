package com.usams.api.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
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
@Table(name = "market_groups")
public class MarketGroupEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    // @ManyToMany
    // @JoinTable(name = "market_group_country", joinColumns = @JoinColumn(name =
    // "market_group_id"), inverseJoinColumns = @JoinColumn(name = "country_id"))
    // private List<CountryEntity> markets;
    @OneToMany(mappedBy = "marketGroup")
    private List<MarketGroupCountryEntity> marketGroupCountries;

    // @OneToMany
    // private List<ServiceEntity> services;

    // @OneToMany
    // private List<ServiceItem> serviceItems;

    @ManyToOne
    private CompanyEntity company;
}