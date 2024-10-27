package com.topservicesmarketing.erp.inventory.model;

public class ProductType {

    private Integer id;
    private String reference;
    private String name;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public ProductType(){}

    public ProductType(Integer id,
                       String reference,
                       String name,
                       Integer active,
                       Long made,
                       Long revised,
                       Long purged) {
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

    public Long getMade() {
        return made;
    }

    public void setMade(Long made) {
        this.made = made;
    }

    public Long getRevised() {
        return revised;
    }

    public void setRevised(Long revised) {
        this.revised = revised;
    }

    public Long getPurged() {
        return purged;
    }

    public void setPurged(Long purged) {
        this.purged = purged;
    }

    @Override
    public String toString() {
        return "{" +
                "\"id\": " + id + "," +
                "\"reference\": \"" + (reference != null ? reference : "") + "\"," +
                "\"name\": \"" + (name != null ? name : "") + "\"," +
                "\"active\": " + active + "," +
                "\"made\": " + (made != null ? made : "null") + "," +
                "\"revised\": " + (revised != null ? revised : "null") + "," +
                "\"purged\": " + (purged != null ? purged : "null") +
                "}";
    }
}
