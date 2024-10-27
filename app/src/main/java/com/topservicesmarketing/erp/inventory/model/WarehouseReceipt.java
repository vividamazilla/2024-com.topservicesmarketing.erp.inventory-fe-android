package com.topservicesmarketing.erp.inventory.model;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

public class WarehouseReceipt {
    private Integer id;
    private String reference;
    private String documentNumber;
    private Date receiptDate;
    private Integer lineCount;
    private Integer client;
    private String client_Name;
    private Integer complete;
    private String altText;
    private Integer user;
    private List<WarehouseReceiptLine> lines;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseReceipt(){}

    public WarehouseReceipt(Integer id,
                            String reference,
                            String documentNumber,
                            Date receiptDate,
                            Integer lineCount,
                            Integer client,
                            String client_Name,
                            Integer complete,
                            String altText,
                            Integer user,
                            List<WarehouseReceiptLine> lines,
                            Integer active,
                            Long made,
                            Long revised,
                            Long purged) {
        this.id = id;
        this.reference = reference;
        this.documentNumber = documentNumber;
        this.receiptDate = receiptDate;
        this.lineCount = lineCount;
        this.client = client;
        this.client_Name = client_Name;
        this.complete = complete;
        this.altText = altText;
        this.user = user;
        this.lines = lines;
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

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public Date getReceiptDate() {
        return receiptDate;
    }

    public void setReceiptDate(Date receiptDate) {
        this.receiptDate = receiptDate;
    }

    public Integer getLineCount() {
        return lineCount;
    }

    public void setLineCount(Integer lineCount) {
        this.lineCount = lineCount;
    }

    public Integer getClient() {
        return client;
    }

    public void setClient(Integer client) {
        this.client = client;
    }

    public String getClient_Name() {
        return client_Name;
    }

    public void setClient_Name(String client_Name) {
        this.client_Name = client_Name;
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

    public List<WarehouseReceiptLine> getLines() {
        return lines;
    }

    public void setLines(List<WarehouseReceiptLine> lines) {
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

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ"); // ISO 8601 format
        return "{"
                + "\"id\": " + id + ", "
                + "\"reference\": \"" + reference + "\", "
                + "\"documentNumber\": \"" + documentNumber + "\", "
                + "\"receiptDate\": \"" + (receiptDate != null ? sdf.format(receiptDate) : null) + "\", "
                + "\"lineCount\": " + lineCount + ", "
                + "\"client\": " + client + ", "
                + "\"client_Name\": \"" + client_Name + "\", "
                + "\"complete\": " + complete + ", "
                + "\"altText\": \"" + altText + "\", "
                + "\"user\": " + user + ", "
                + "\"lines\": " + (lines != null ? lines.stream().map(Object::toString).collect(Collectors.joining(", ", "[", "]")) : "null") + ", "
                + "\"active\": " + active + ", "
                + "\"made\": " + (made != null ? made : "null") + ", "
                + "\"revised\": " + (revised != null ? revised : "null") + ", "
                + "\"purged\": " + (purged != null ? purged : "null")
                + "}";
    }
}
