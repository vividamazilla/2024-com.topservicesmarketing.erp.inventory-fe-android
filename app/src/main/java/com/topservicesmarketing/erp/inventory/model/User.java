package com.topservicesmarketing.erp.inventory.model;

public class User {

    public enum Identity{
        ADMIN, CLIENT , STAFF, SALES, DRIVER, WAREHOUSE, FM;
    }

    private Integer id;
    private String reference;
    private String identifier;
    private String password;
    private Identity identity;
    private Client client;
    private String name;
    private String email;
    private String contact;
    private Long employedSince;
    private String locale;
    private Integer avatar;
    private Integer activated;
    private String altText;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public User(){}

    public User(Integer id,
                String reference,
                String identifier,
                String password,
                Identity identity,
                Client client,
                String name,
                String email,
                String contact,
                Long employedSince,
                String locale,
                Integer avatar,
                Integer activated,
                String altText,
                Integer active,
                Long made,
                Long revised,
                Long purged) {
        this.id = id;
        this.reference = reference;
        this.identifier = identifier;
        this.password = password;
        this.identity = identity;
        this.client = client;
        this.name = name;
        this.email = email;
        this.contact = contact;
        this.employedSince = employedSince;
        this.locale = locale;
        this.avatar = avatar;
        this.activated = activated;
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

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Identity getIdentity() {
        return identity;
    }

    public void setIdentity(Identity identity) {
        this.identity = identity;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public Long getEmployedSince() {
        return employedSince;
    }

    public void setEmployedSince(Long employedSince) {
        this.employedSince = employedSince;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public Integer getAvatar() {
        return avatar;
    }

    public void setAvatar(Integer avatar) {
        this.avatar = avatar;
    }

    public Integer getActivated() {
        return activated;
    }

    public void setActivated(Integer activated) {
        this.activated = activated;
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
