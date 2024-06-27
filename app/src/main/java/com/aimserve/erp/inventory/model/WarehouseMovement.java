package com.aimserve.erp.inventory.model;

import java.sql.Date;
import java.util.List;

public class WarehouseMovement {
    private Integer id;
    private String reference;
    private String documentNumber;
    private Date movementDate;
    private Integer lineCount;
    private Integer complete;
    private String altText;
    private Integer user;
    private List<WarehouseMovementLine> lines;
    private List<WarehouseMovementLine> inLines;
    private List<WarehouseMovementLine> outLines;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseMovement(){}

    public WarehouseMovement(Integer id,
                             String reference,
                             String documentNumber,
                             Integer lineCount,
                             Date movementDate,
                             Integer complete,
                             String altText,
                             Integer user,
                             List<WarehouseMovementLine> lines,
                             List<WarehouseMovementLine> outLines,
                             List<WarehouseMovementLine> inLines,
                             Integer active,
                             Long made,
                             Long revised,
                             Long purged) {
        this.id = id;
        this.reference = reference;
        this.documentNumber = documentNumber;
        this.lineCount = lineCount;
        this.movementDate = movementDate;
        this.complete = complete;
        this.altText = altText;
        this.user = user;
        this.lines = lines;
        this.outLines = outLines;
        this.inLines = inLines;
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

    public Date getMovementDate() {
        return movementDate;
    }

    public void setMovementDate(Date movementDate) {
        this.movementDate = movementDate;
    }

    public Integer getLineCount() {
        return lineCount;
    }

    public void setLineCount(Integer lineCount) {
        this.lineCount = lineCount;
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

    public List<WarehouseMovementLine> getLines() {
        return lines;
    }

    public void setLines(List<WarehouseMovementLine> lines) {
        this.lines = lines;
    }

    public List<WarehouseMovementLine> getInLines() {
        return inLines;
    }

    public void setInLines(List<WarehouseMovementLine> inLines) {
        this.inLines = inLines;
    }

    public List<WarehouseMovementLine> getOutLines() {
        return outLines;
    }

    public void setOutLines(List<WarehouseMovementLine> outLines) {
        this.outLines = outLines;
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
