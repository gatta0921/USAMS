package com.usams.api.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "companies")
// public class CompanyEntity {
//     @Id
//     @GeneratedValue(strategy = GenerationType.UUID)
//     private String id;
//     private String name;

//     @ManyToOne
//     private CompanyTypeEntity companyType;

//     @OneToMany(mappedBy = "company")
//     private List<BranchEntity> branches;

//     // @ManyToOne
//     // private InvoiceDueDateType invoiceDueDateType;
//     // private Integer invoiceDueDays;

//     private Boolean isProxy;
// }

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "companies")

public class CompanyEntity implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;

    @ManyToOne
    private CompanyTypeEntity companyType;

    @OneToMany(mappedBy = "company")
    private List<BranchEntity> branches;

    // api側でapikeyを保存しておく必要はない？
    // @Column(unique = true, length = 512)
    // private String apiKey;

    @Override
    public String getPassword() {
        // return apiKey;
        return null;
    }

    @Override
    public String getUsername() {
        return id;
        // return company.getId();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptySet();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
