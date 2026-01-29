package com.taller.spring.infrastructure.adapter.out.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "stateorregions")
public class StateRegionsEntity {
    @Id
    @NotBlank
    @Column(length = 6, nullable = false)
    private String code;

    @NotBlank
    @Column(length = 60, nullable = false)
    private String name;


    @NotBlank
    @Column(name = "countryid", length = 6, nullable = false)
    private String countryId;

    @NotBlank
    @Column(name = "code2", length = 2, nullable = false, unique = true)
    private String code2;

    public StateRegionsEntity() {
    }

    public StateRegionsEntity(@NotBlank String code, @NotBlank String name, @NotBlank String countryId,
            @NotBlank String code2) {
        this.code = code;
        this.name = name;
        this.countryId = countryId;
        this.code2 = code2;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountryId() {
        return countryId;
    }

    public String getCode2() {
        return code2;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public void setCode2(String code2) {
        this.code2 = code2;
    }



}