package com.topservicesmarketing.erp.inventory.model;

import java.sql.Timestamp;

public class StoreGrade {
    private Integer id;
    private String reference;
    private String name;
    private Integer active;
    private Timestamp made;
    private Timestamp revised;
    private Timestamp purged;

    public StoreGrade(){};

    public StoreGrade(Integer id, String reference, String name, Integer active, Timestamp made, Timestamp revised, Timestamp purged) {
        this.id = id;
        this.reference = reference;
        this.name = name;
        this.active = active;
        this.made = made;
        this.revised = revised;
        this.purged = purged;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(Integer active) {
        this.active = active;
    }

    public Timestamp getMade() {
        return made;
    }

    public void setMade(Timestamp made) {
        this.made = made;
    }

    public Timestamp getRevised() {
        return revised;
    }

    public void setRevised(Timestamp revised) {
        this.revised = revised;
    }

    public Timestamp getPurged() {
        return purged;
    }

    public void setPurged(Timestamp purged) {
        this.purged = purged;
    }
}
