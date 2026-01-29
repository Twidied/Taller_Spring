package com.taller.spring.infrastructure.adapter.out.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Table(name = "citiesormunicipalities")
public class CityEntity {
    @Id
    @Column(length = 6)
    private String id;

    @NotEmpty
    @Column(length = 60)
    private String name;

    @NotEmpty
    @Column(name = "stateregid", length = 6, nullable = false)
    private String statereId;

    @NotEmpty
    @Column(length = 2, nullable = false)
    private String code;
    
    public CityEntity() {
    }

    public CityEntity(String id, @NotEmpty String name, @NotEmpty String statereId, @NotEmpty String code) {
        this.id = id;
        this.name = name;
        this.statereId = statereId;
        this.code = code;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatereId() {
        return statereId;
    }

    public void setStatereId(String statereId) {
        this.statereId = statereId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    

}
