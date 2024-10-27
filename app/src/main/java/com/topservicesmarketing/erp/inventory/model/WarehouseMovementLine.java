package com.topservicesmarketing.erp.inventory.model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class WarehouseMovementLine {

    private Integer id;
    private String reference;
    private Integer movement;
    private WarehouseProduct product;
    private String product_Name;
    private Integer quantityIn;
    private Integer quantityOut;
    private Integer quantity;
    private WarehouseLocator locator;
    private String locator_Name;
    private WarehouseLocator locatorTo;
    private String locatorTo_Name;
    private String altText;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseMovementLine(){}

    public WarehouseMovementLine(WarehouseProduct product){
        this.product = product;
        this.product_Name = product.getName();
    }

    public WarehouseMovementLine(Integer id,
                                 String reference,
                                 Integer movement,
                                 WarehouseProduct product,
                                 String product_Name,
                                 Integer quantityIn,
                                 Integer quantityOut,
                                 Integer quantity,
                                 WarehouseLocator locator,
                                 String locator_Name,
                                 WarehouseLocator locatorTo,
                                 String locatorTo_Name,
                                 String altText,
                                 Integer active,
                                 Long made,
                                 Long revised,
                                 Long purged) {
        this.id = id;
        this.reference = reference;
        this.movement = movement;
        this.product = product;
        this.product_Name = product_Name;
        this.quantityIn = quantityIn;
        this.quantityOut = quantityOut;
        this.quantity = quantity;
        this.locator = locator;
        this.locator_Name = locator_Name;
        this.locatorTo = locatorTo;
        this.locatorTo_Name = locatorTo_Name;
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

    public Integer getMovement() {
        return movement;
    }

    public void setMovement(Integer movement) {
        this.movement = movement;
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

    public Integer getQuantityIn() {
        return quantityIn;
    }

    public void setQuantityIn(Integer quantityIn) {
        this.quantityIn = quantityIn;
    }

    public Integer getQuantityOut() {
        return quantityOut;
    }

    public void setQuantityOut(Integer quantityOut) {
        this.quantityOut = quantityOut;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public WarehouseLocator getLocator() {
        return locator;
    }

    public void setLocator(WarehouseLocator locator) {
        this.locator = locator;
    }

    public String getLocator_Name() {
        return locator_Name;
    }

    public void setLocator_Name(String locator_Name) {
        this.locator_Name = locator_Name;
    }

    public WarehouseLocator getLocatorTo() {
        return locatorTo;
    }

    public void setLocatorTo(WarehouseLocator locatorTo) {
        this.locatorTo = locatorTo;
    }

    public String getLocatorTo_Name() {
        return locatorTo_Name;
    }

    public void setLocatorTo_Name(String locatorTo_Name) {
        this.locatorTo_Name = locatorTo_Name;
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
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ"); // ISO 8601 format
        return "{"
                + "\"id\": " + id + ", "
                + "\"reference\": \"" + reference + "\", "
                + "\"movement\": " + movement + ", "
                + "\"product\": " + (product != null ? product.toString() : "null") + ", "
                + "\"product_Name\": \"" + product_Name + "\", "
                + "\"quantityIn\": " + quantityIn + ", "
                + "\"quantityOut\": " + quantityOut + ", "
                + "\"quantity\": " + quantity + ", "
                + "\"locator\": " + (locator != null ? locator.toString() : "null") + ", "
                + "\"locator_Name\": \"" + locator_Name + "\", "
                + "\"locatorTo\": " + (locatorTo != null ? locatorTo.toString() : "null") + ", "
                + "\"locatorTo_Name\": \"" + locatorTo_Name + "\", "
                + "\"altText\": \"" + altText + "\", "
                + "\"active\": " + active + ", "
                + "\"made\": " + (made != null ? "\"" + sdf.format(new Date(made)) + "\"" : "null") + ", "
                + "\"revised\": " + (revised != null ? "\"" + sdf.format(new Date(revised)) + "\"" : "null") + ", "
                + "\"purged\": " + (purged != null ? purged : "null")
                + "}";
    }
}
