package com.topservicesmarketing.erp.inventory.model;

public class Client {

    private Integer id;
    private String reference;
    private String name;
    private User salesFollowUp;
    private String profile;
    private String contactEmail;
    private String contact;
    private String contactPerson;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public Client(){}

    public Client(Integer id,
                  String reference,
                  String name,
                  User salesFollowUp,
                  String profile,
                  String contactEmail,
                  String contact,
                  String contactPerson,
                  Integer active,
                  Long made,
                  Long revised,
                  Long purged) {
        this.id = id;
        this.reference = reference;
        this.name = name;
        this.salesFollowUp = salesFollowUp;
        this.profile = profile;
        this.contactEmail = contactEmail;
        this.contact = contact;
        this.contactPerson = contactPerson;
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

    public User getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(User salesFollowUp) {
        this.salesFollowUp = salesFollowUp;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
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
