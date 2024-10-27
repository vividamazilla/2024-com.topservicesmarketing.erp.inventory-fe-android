package com.topservicesmarketing.erp.inventory.model;

public class WarehouseStock {

    private Integer id;
    private String reference;
    private WarehouseLocator locator;
    private WarehouseProduct product;
    private String product_Name;
    private Integer quantity;
    private String altText;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseStock(){}

    public WarehouseStock(Integer id,
                          String reference,
                          WarehouseLocator locator,
                          WarehouseProduct product,
                          String product_Name,
                          Integer quantity,
                          String altText,
                          Integer active,
                          Long made,
                          Long revised,
                          Long purged) {
        this.id = id;
        this.reference = reference;
        this.locator = locator;
        this.product = product;
        this.product_Name = product_Name;
        this.quantity = quantity;
        this.altText = altText;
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

    public WarehouseLocator getLocator() {
        return locator;
    }

    public void setLocator(WarehouseLocator locator) {
        this.locator = locator;
    }

    public WarehouseProduct getProduct() {
        return product;
    }

    public void setProduct(WarehouseProduct product) {
        this.product = product;
    }

    public String getProduct_Name() {
        return product_Name;
    }

    public void setProduct_Name(String product_Name) {
        this.product_Name = product_Name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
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
}
