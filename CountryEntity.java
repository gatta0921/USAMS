package com.usams.api.Entity;

import java.util.List;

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

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "countries")

public class CountryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    // @ManyToMany(mappedBy = "markets")
    // private List<MarketGroupEntity> marketGroups;
    @OneToMany(mappedBy = "country")
    private List<MarketGroupCountryEntity> marketGroupCountries;

    @OneToMany(mappedBy = "country") // mappedByがないと自動でcountires_citiesテーブルが作成される
    private List<CityEntity> cities;
}
