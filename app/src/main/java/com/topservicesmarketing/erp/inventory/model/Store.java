package com.topservicesmarketing.erp.inventory.model;

import java.math.BigDecimal;

public class Store {

    public enum GeoSystem{
        GOOGLE, BAIDU, AUTONAVI;
    }

    private Integer id;
    private String reference;
    private String name;
    private String information;
    private String addressLine;
    private String tel;
    private Integer region;
    private Integer merchant;
    private Integer salesFollowUp;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private GeoSystem geoSystem;
    private Integer geoPin;
    private StoreGrade storeGrade;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public Store(){}

    public Store(Integer id,
                 String reference,
                 String name,
                 String information,
                 String addressLine,
                 String tel,
                 Integer region,
                 Integer merchant,
                 Integer salesFollowUp,
                 BigDecimal geoLatitude,
                 BigDecimal geoLongitude,
                 GeoSystem geoSystem,
                 Integer geoPin,
                 StoreGrade storeGrade,
                 Integer active,
                 Long made,
                 Long revised,
                 Long purged) {
        this.id = id;
        this.reference = reference;
        this.name = name;
        this.information = information;
        this.addressLine = addressLine;
        this.tel = tel;
        this.region = region;
        this.merchant = merchant;
        this.salesFollowUp = salesFollowUp;
        this.geoLatitude = geoLatitude;
        this.geoLongitude = geoLongitude;
        this.geoSystem = geoSystem;
        this.geoPin = geoPin;
        this.storeGrade = storeGrade;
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

    public String getAddressLine() {
        return addressLine;
    }

    public void setAddressLine(String addressLine) {
        this.addressLine = addressLine;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public Integer getRegion() {
        return region;
    }

    public void setRegion(Integer region) {
        this.region = region;
    }

    public Integer getMerchant() {
        return merchant;
    }

    public void setMerchant(Integer merchant) {
        this.merchant = merchant;
    }

    public Integer getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(Integer salesFollowUp) {
        this.salesFollowUp = salesFollowUp;
    }

    public BigDecimal getGeoLatitude() {
        return geoLatitude;
    }

    public void setGeoLatitude(BigDecimal geoLatitude) {
        this.geoLatitude = geoLatitude;
    }

    public BigDecimal getGeoLongitude() {
        return geoLongitude;
    }

    public void setGeoLongitude(BigDecimal geoLongitude) {
        this.geoLongitude = geoLongitude;
    }

    public GeoSystem getGeoSystem() {
        return geoSystem;
    }

    public void setGeoSystem(GeoSystem geoSystem) {
        this.geoSystem = geoSystem;
    }

    public Integer getGeoPin() {
        return geoPin;
    }

    public void setGeoPin(Integer geoPin) {
        this.geoPin = geoPin;
    }

    public StoreGrade getStoreGrade() {
        return storeGrade;
    }

    public void setStoreGrade(StoreGrade storeGrade) {
        this.storeGrade = storeGrade;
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
