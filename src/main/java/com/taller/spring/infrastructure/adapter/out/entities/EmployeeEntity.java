package com.taller.spring.infrastructure.adapter.out.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "employees")
public class EmployeeEntity {
    @Id
    @NotBlank
    @Column(nullable = false)
    private Integer id;

    
    @NotNull
    @Column(name = "personid", length = 20, nullable = false)
    private String personId;

    @NotNull
    @Column(name = "date_birth", nullable = false)
    private LocalDate dateBirth;

    
    @NotNull
    @Column(name = "epsid", nullable = false)
    private Integer epsId;

    
    @NotNull
    @Column(name = "arlid", nullable = false)
    private Integer arlId;

    
    @NotNull
    @Column(name = "pensionfundid", nullable = false)
    private Integer pensionfundId;

    
    @NotNull
    @Column(name = "typeemployeeid", nullable = false)
    private Integer typeemployeeId;


    public EmployeeEntity() {
    }


    public EmployeeEntity(@NotBlank Integer id, String personId, LocalDate dateBirth, Integer epsId, Integer arlId,
            Integer pensionfundId, Integer typeemployeeId) {
        this.id = id;
        this.personId = personId;
        this.dateBirth = dateBirth;
        this.epsId = epsId;
        this.arlId = arlId;
        this.pensionfundId = pensionfundId;
        this.typeemployeeId = typeemployeeId;
    }


    public Integer getId() {
        return id;
    }


    public String getPersonId() {
        return personId;
    }


    public LocalDate getDateBirth() {
        return dateBirth;
    }


    public Integer getEpsId() {
        return epsId;
    }


    public Integer getArlId() {
        return arlId;
    }


    public Integer getPensionfundId() {
        return pensionfundId;
    }


    public Integer getTypeemployeeId() {
        return typeemployeeId;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public void setPersonId(String personId) {
        this.personId = personId;
    }


    public void setDateBirth(LocalDate dateBirth) {
        this.dateBirth = dateBirth;
    }


    public void setEpsId(Integer epsId) {
        this.epsId = epsId;
    }


    public void setArlId(Integer arlId) {
        this.arlId = arlId;
    }


    public void setPensionfundId(Integer pensionfundId) {
        this.pensionfundId = pensionfundId;
    }


    public void setTypeemployeeId(Integer typeemployeeId) {
        this.typeemployeeId = typeemployeeId;
    }

    
}
