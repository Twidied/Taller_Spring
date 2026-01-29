package com.taller.spring.infrastructure.adapter.out.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;


@Entity
@Table(name = "countries")
public class CountryEntity {
    @Id
    @Column(length = 6)
    private String id;

    @NotEmpty
    @Column(length = 6, unique = true)
    private String isocode;

    @NotEmpty
    @Column(length = 60)
    private String name;


    public CountryEntity() {
    }

    public CountryEntity(String id, @NotEmpty String isocode, @NotEmpty String name) {
        this.id = id;
        this.isocode = isocode;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIsocode() {
        return isocode;
    }

    public void setIsocode(String isocode) {
        this.isocode = isocode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    
}