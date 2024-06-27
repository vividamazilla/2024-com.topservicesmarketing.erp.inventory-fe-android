package com.aimserve.erp.inventory.model;

import java.sql.Date;
import java.util.List;

public class WarehouseShipment {
    private Integer id;
    private String reference;
    private String documentNumber;
    private Date shipmentDate;
    private Integer lineCount;
    private Store store;
    private String store_Name;
    private Integer complete;
    private String altText;
    private Integer user;
    private List<WarehouseShipmentLine> lines;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseShipment(){}

    public WarehouseShipment(Integer id,
                             String reference,
                             String documentNumber,
                             Date shipmentDate,
                             Integer lineCount,
                             Store store,
                             String store_Name,
                             Integer complete,
                             String altText,
                             List<WarehouseShipmentLine> lines,
                             Integer user,
                             Integer active,
                             Long made,
                             Long revised,
                             Long purged) {
        this.id = id;
        this.reference = reference;
        this.documentNumber = documentNumber;
        this.shipmentDate = shipmentDate;
        this.lineCount = lineCount;
        this.store = store;
        this.store_Name = store_Name;
        this.complete = complete;
        this.altText = altText;
        this.lines = lines;
        this.user = user;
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

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public Date getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(Date shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public Integer getLineCount() {
        return lineCount;
    }

    public void setLineCount(Integer lineCount) {
        this.lineCount = lineCount;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public String getStore_Name() {
        return store_Name;
    }

    public void setStore_Name(String store_Name) {
        this.store_Name = store_Name;
    }

    public Integer getComplete() {
        return complete;
    }

    public void setComplete(Integer complete) {
        this.complete = complete;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }

    public Integer getUser() {
        return user;
    }

    public void setUser(Integer user) {
        this.user = user;
    }

    public List<WarehouseShipmentLine> getLines() {
        return lines;
    }

    public void setLines(List<WarehouseShipmentLine> lines) {
        this.lines = lines;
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
