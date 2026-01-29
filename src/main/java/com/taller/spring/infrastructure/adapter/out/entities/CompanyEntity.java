package com.taller.spring.infrastructure.adapter.out.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "companies")
public class CompanyEntity {

    @Id
    @Column(length = 20)
    private String nui;

    @Column(length = 80)
    private String name;

    @Column(length = 6)
    private String cityId;

    @Column(name = "contact_name", length = 80, unique = true)
    private String contactName;

    @Column(length = 100, unique = true)
    private String emailcorp;

    @Column(name = "email_contact", length = 100, unique = true)
    private String emailContact;


    public CompanyEntity() {
    }

    public CompanyEntity(String nui, String name, String cityId, String contactName, String emailcorp,
            String emailContact) {
        this.nui = nui;
        this.name = name;
        this.cityId = cityId;
        this.contactName = contactName;
        this.emailcorp = emailcorp;
        this.emailContact = emailContact;
    }

    public String getNui() {
        return nui;
    }

    public void setNui(String nui) {
        this.nui = nui;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCityId() {
        return cityId;
    }

    public void setCityId(String cityId) {
        this.cityId = cityId;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getEmailcorp() {
        return emailcorp;
    }

    public void setEmailcorp(String emailcorp) {
        this.emailcorp = emailcorp;
    }

    public String getEmailContact() {
        return emailContact;
    }

    public void setEmailContact(String emailContact) {
        this.emailContact = emailContact;
    }

    
}

