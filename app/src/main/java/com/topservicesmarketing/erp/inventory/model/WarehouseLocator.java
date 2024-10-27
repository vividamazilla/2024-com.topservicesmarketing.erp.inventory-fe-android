package com.topservicesmarketing.erp.inventory.model;

public class WarehouseLocator {

    private Integer id;
    private String reference;
    private String number;
    private String name;
    private Warehouse warehouse;
    private String altText;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseLocator(){};

    public WarehouseLocator(Integer id,
                            String reference,
                            String number,
                            Warehouse warehouse,
                            String name,
                            String altText,
                            Long made,
                            Integer active,
                            Long revised,
                            Long purged) {
        this.id = id;
        this.reference = reference;
        this.number = number;
        this.warehouse = warehouse;
        this.name = name;
        this.altText = altText;
        this.made = made;
        this.active = active;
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

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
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
        return "{"
                + "\"id\": " + id + ", "
                + "\"reference\": \"" + reference + "\", "
                + "\"number\": \"" + number + "\", "
                + "\"name\": \"" + name + "\", "
                + "\"warehouse\": " + (warehouse != null ? warehouse.toString() : "null") + ", "
                + "\"altText\": \"" + altText + "\", "
                + "\"active\": " + active + ", "
                + "\"made\": " + made + ", "
                + "\"revised\": " + revised + ", "
                + "\"purged\": " + purged
                + "}";
    }
}
