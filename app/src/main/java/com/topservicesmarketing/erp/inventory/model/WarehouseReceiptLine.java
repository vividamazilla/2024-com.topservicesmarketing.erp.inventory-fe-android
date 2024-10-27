package com.topservicesmarketing.erp.inventory.model;

public class WarehouseReceiptLine {

    private Integer id;
    private String reference;
    private Integer receipt;
    private WarehouseProduct product;
    private String product_Name;
    private WarehouseLocator locator;
    private Integer quantityExpected;
    private Integer quantityScanned;
    private Integer lineNumber;
    private Integer purchaseOrderLine;
    private String altText;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseReceiptLine() {}

    public WarehouseReceiptLine(Integer id,
                                String reference,
                                Integer receipt,
                                WarehouseProduct product,
                                String product_Name,
                                WarehouseLocator locator,
                                Integer quantityExpected,
                                Integer quantityScanned,
                                Integer lineNumber,
                                Integer purchaseOrderLine,
                                String altText,
                                Integer active,
                                Long made,
                                Long revised,
                                Long purged) {
        this.id = id;
        this.reference = reference;
        this.receipt = receipt;
        this.product = product;
        this.product_Name = product_Name;
        this.locator = locator;
        this.quantityExpected = quantityExpected;
        this.quantityScanned = quantityScanned;
        this.lineNumber = lineNumber;
        this.purchaseOrderLine = purchaseOrderLine;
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

    public Integer getReceipt() {
        return receipt;
    }

    public void setReceipt(Integer receipt) {
        this.receipt = receipt;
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

    public Integer getQuantityExpected() {
        return quantityExpected;
    }

    public void setQuantityExpected(Integer quantityExpected) {
        this.quantityExpected = quantityExpected;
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

    public Integer getPurchaseOrderLine() {
        return purchaseOrderLine;
    }

    public void setPurchaseOrderLine(Integer purchaseOrderLine) {
        this.purchaseOrderLine = purchaseOrderLine;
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
                + "\"receipt\": " + receipt + ", "
                + "\"product\": " + (product != null ? product.toString() : "null") + ", "
                + "\"product_Name\": \"" + product_Name + "\", "
                + "\"locator\": " + (locator != null ? locator.toString() : "null") + ", "
                + "\"quantityExpected\": " + quantityExpected + ", "
                + "\"quantityScanned\": " + quantityScanned + ", "
                + "\"lineNumber\": " + lineNumber + ", "
                + "\"purchaseOrderLine\": " + purchaseOrderLine + ", "
                + "\"altText\": \"" + altText + "\", "
                + "\"active\": " + active + ", "
                + "\"made\": " + made + ", "
                + "\"revised\": " + revised + ", "
                + "\"purged\": " + purged
                + "}";
    }
}
