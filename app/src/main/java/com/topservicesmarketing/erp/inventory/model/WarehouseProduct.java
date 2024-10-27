package com.topservicesmarketing.erp.inventory.model;

import java.math.BigDecimal;

public class WarehouseProduct {

    public enum WeightClass {
        g, kg, lb, oz;
    }

    public enum VolumnClass {
        mL, L;
    }

    public enum StockStatus {
        F2_3D, IN_STOCK, OUT_OF_STOCK, PRE_ORDER;
    }

    private Integer id;
    private String reference;
    private String name;
    private String information;
    private String photo;
    private ProductType productType;
    private Integer client;
    private Integer clientAgent;
    private String barCode;
    private String sku;
    private BigDecimal price;
    private BigDecimal weight;
    private WeightClass weightClass;
    private BigDecimal volumn;
    private VolumnClass volumnClass;
    private Integer stockQuantity;
    private StockStatus stockStatus;
    private Integer analyticsClick;
    private Integer analyticsDetails;
    private Integer analyticsPurchaseAdd;
    private Integer analyticsPurchaseRemove;
    private Integer readonly;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public WarehouseProduct(){}

    public WarehouseProduct(Integer id,
                            String reference,
                            String name,
                            String information,
                            String photo,
                            ProductType productType,
                            Integer client,
                            Integer clientAgent,
                            String barCode,
                            String sku,
                            BigDecimal price,
                            BigDecimal weight,
                            BigDecimal volumn,
                            WeightClass weightClass,
                            VolumnClass volumnClass,
                            Integer stockQuantity,
                            StockStatus stockStatus,
                            Integer analyticsClick,
                            Integer analyticsDetails,
                            Integer analyticsPurchaseAdd,
                            Integer analyticsPurchaseRemove,
                            Integer readonly,
                            Integer active,
                            Long made,
                            Long revised,
                            Long purged) {
        this.id = id;
        this.reference = reference;
        this.name = name;
        this.information = information;
        this.photo = photo;
        this.productType = productType;
        this.client = client;
        this.clientAgent = clientAgent;
        this.barCode = barCode;
        this.sku = sku;
        this.price = price;
        this.weight = weight;
        this.volumn = volumn;
        this.weightClass = weightClass;
        this.volumnClass = volumnClass;
        this.stockQuantity = stockQuantity;
        this.stockStatus = stockStatus;
        this.analyticsClick = analyticsClick;
        this.analyticsDetails = analyticsDetails;
        this.analyticsPurchaseAdd = analyticsPurchaseAdd;
        this.analyticsPurchaseRemove = analyticsPurchaseRemove;
        this.readonly = readonly;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInformation() {
        return information;
    }

    public void setInformation(String information) {
        this.information = information;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public ProductType getProductType() {
        return productType;
    }

    public void setProductType(ProductType productType) {
        this.productType = productType;
    }

    public Integer getClient() {
        return client;
    }

    public void setClient(Integer client) {
        this.client = client;
    }

    public Integer getClientAgent() {
        return clientAgent;
    }

    public void setClientAgent(Integer clientAgent) {
        this.clientAgent = clientAgent;
    }

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public WeightClass getWeightClass() {
        return weightClass;
    }

    public void setWeightClass(WeightClass weightClass) {
        this.weightClass = weightClass;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public BigDecimal getVolumn() {
        return volumn;
    }

    public void setVolumn(BigDecimal volumn) {
        this.volumn = volumn;
    }

    public VolumnClass getVolumnClass() {
        return volumnClass;
    }

    public void setVolumnClass(VolumnClass volumnClass) {
        this.volumnClass = volumnClass;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Integer getAnalyticsClick() {
        return analyticsClick;
    }

    public void setAnalyticsClick(Integer analyticsClick) {
        this.analyticsClick = analyticsClick;
    }

    public StockStatus getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(StockStatus stockStatus) {
        this.stockStatus = stockStatus;
    }

    public Integer getAnalyticsDetails() {
        return analyticsDetails;
    }

    public void setAnalyticsDetails(Integer analyticsDetails) {
        this.analyticsDetails = analyticsDetails;
    }

    public Integer getAnalyticsPurchaseAdd() {
        return analyticsPurchaseAdd;
    }

    public void setAnalyticsPurchaseAdd(Integer analyticsPurchaseAdd) {
        this.analyticsPurchaseAdd = analyticsPurchaseAdd;
    }

    public Integer getAnalyticsPurchaseRemove() {
        return analyticsPurchaseRemove;
    }

    public void setAnalyticsPurchaseRemove(Integer analyticsPurchaseRemove) {
        this.analyticsPurchaseRemove = analyticsPurchaseRemove;
    }

    public Integer getReadonly() {
        return readonly;
    }

    public void setReadonly(Integer readonly) {
        this.readonly = readonly;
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
                + "\"name\": \"" + name + "\", "
                + "\"information\": \"" + (information != null ? information : "") + "\", "
                + "\"photo\": \"" + (photo != null ? photo : "") + "\", "
                + "\"productType\": " + (productType != null ? productType.toString() : "null") + ", "
                + "\"client\": " + client + ", "
                + "\"clientAgent\": " + clientAgent + ", "
                + "\"barCode\": \"" + barCode + "\", "
                + "\"sku\": \"" + (sku != null ? sku : "") + "\", "
                + "\"price\": " + price + ", "
                + "\"weight\": " + weight + ", "
                + "\"weightClass\": \"" + (weightClass != null ? weightClass.name() : "") + "\", "
                + "\"volumn\": " + volumn + ", "
                + "\"volumnClass\": \"" + (volumnClass != null ? volumnClass.name() : "") + "\", "
                + "\"stockQuantity\": " + stockQuantity + ", "
                + "\"stockStatus\": \"" + (stockStatus != null ? stockStatus.name() : "") + "\", "
                + "\"analyticsClick\": " + analyticsClick + ", "
                + "\"analyticsDetails\": " + analyticsDetails + ", "
                + "\"analyticsPurchaseAdd\": " + analyticsPurchaseAdd + ", "
                + "\"analyticsPurchaseRemove\": " + analyticsPurchaseRemove + ", "
                + "\"readonly\": " + readonly + ", "
                + "\"active\": " + active + ", "
                + "\"made\": " + made + ", "
                + "\"revised\": " + revised + ", "
                + "\"purged\": " + purged
                + "}";
    }
}
