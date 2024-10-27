package com.topservicesmarketing.erp.inventory.model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class WarehouseStockTakeLine {
    private Integer id;
    private String reference;
    private Integer stocktake;
    private WarehouseLocator locator;
    private WarehouseProduct product;
    private String product_Name;
    private Integer quantityScanned;
    private Integer lineNumber;
    private String altText;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public  WarehouseStockTakeLine(){}

    public WarehouseStockTakeLine(Integer id,
                                  String reference,
                                  Integer stocktake,
                                  WarehouseLocator locator,
                                  WarehouseProduct product,
                                  String product_Name,
                                  Integer quantityScanned,
                                  Integer lineNumber,
                                  String altText,
                                  Integer active,
                                  Long made,
                                  Long revised,
                                  Long purged) {
        this.id = id;
        this.reference = reference;
        this.stocktake = stocktake;
        this.locator = locator;
        this.product = product;
        this.product_Name = product_Name;
        this.quantityScanned = quantityScanned;
        this.lineNumber = lineNumber;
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

    public Integer getStocktake() {
        return stocktake;
    }

    public void setStocktake(Integer stocktake) {
        this.stocktake = stocktake;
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

    public Integer getQuantityScanned() {
        return quantityScanned;
    }

    public void setQuantityScanned(Integer quantityScanned) {
        this.quantityScanned = quantityScanned;
    }

    public Integer getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(Integer lineNumber) {
        this.lineNumber = lineNumber;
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
                + "\"stocktake\": " + stocktake + ", "
                + "\"locator\": " + (locator != null ? locator.toString() : "null") + ", "
                + "\"product\": " + (product != null ? product.toString() : "null") + ", "
                + "\"product_Name\": \"" + product_Name + "\", "
                + "\"quantityScanned\": " + quantityScanned + ", "
                + "\"lineNumber\": " + lineNumber + ", "
                + "\"altText\": \"" + altText + "\", "
                + "\"active\": " + active + ", "
                + "\"made\": " + (made != null ? "\"" + sdf.format(new Date(made)) + "\"" : "null") + ", "
                + "\"revised\": " + (revised != null ? "\"" + sdf.format(new Date(revised)) + "\"" : "null") + ", "
                + "\"purged\": " + (purged != null ? purged : "null")
                + "}";
    }
}
