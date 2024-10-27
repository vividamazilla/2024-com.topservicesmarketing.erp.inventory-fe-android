package com.topservicesmarketing.erp.inventory.model;

public class WarehouseShipmentLine {
    private Integer id;
    private String reference;
    private Integer shipment;
    private WarehouseProduct product;
    private String product_Name;
    private WarehouseLocator locator;
    private Integer quantityExcepted;
    private Integer quantityScanned;
    private Integer lineNumber;
    private Integer salesOrderLine;
    private String altText;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseShipmentLine(){}

    public WarehouseShipmentLine(Integer id,
                                 String reference,
                                 Integer shipment,
                                 WarehouseProduct product,
                                 String product_Name,
                                 WarehouseLocator locator,
                                 Integer quantityExcepted,
                                 Integer quantityScanned,
                                 Integer lineNumber,
                                 Integer salesOrderLine,
                                 String altText,
                                 Integer active,
                                 Long made,
                                 Long revised,
                                 Long purged) {
        this.id = id;
        this.reference = reference;
        this.shipment = shipment;
        this.product = product;
        this.product_Name = product_Name;
        this.locator = locator;
        this.quantityExcepted = quantityExcepted;
        this.quantityScanned = quantityScanned;
        this.lineNumber = lineNumber;
        this.salesOrderLine = salesOrderLine;
        this.altText = altText;
        this.active = active;
        this.made = made;
        this.revised = revised;
        this.purged = purged;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Integer getShipment() {
        return shipment;
    }

    public void setShipment(Integer shipment) {
        this.shipment = shipment;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public WarehouseLocator getLocator() {
        return locator;
    }

    public void setLocator(WarehouseLocator locator) {
        this.locator = locator;
    }

    public Integer getQuantityExcepted() {
        return quantityExcepted;
    }

    public void setQuantityExcepted(Integer quantityExcepted) {
        this.quantityExcepted = quantityExcepted;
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

    public Integer getSalesOrderLine() {
        return salesOrderLine;
    }

    public void setSalesOrderLine(Integer salesOrderLine) {
        this.salesOrderLine = salesOrderLine;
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
                + "\"shipment\": " + shipment + ", "
                + "\"product\": " + (product != null ? product.toString() : "null") + ", "
                + "\"product_Name\": \"" + product_Name + "\", "
                + "\"locator\": " + (locator != null ? locator.toString() : "null") + ", "
                + "\"quantityExcepted\": " + quantityExcepted + ", "
                + "\"quantityScanned\": " + quantityScanned + ", "
                + "\"lineNumber\": " + lineNumber + ", "
                + "\"salesOrderLine\": " + salesOrderLine + ", "
                + "\"altText\": \"" + altText + "\", "
                + "\"active\": " + active + ", "
                + "\"made\": " + made + ", "
                + "\"revised\": " + revised + ", "
                + "\"purged\": " + purged
                + "}";
    }
}
