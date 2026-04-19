package com.re.session09_04.dto;

public class VendorRegistration {
    private String fullName;
    private String phoneNumber;
    private String shopName;
    private String taxCode;

    public VendorRegistration() {
    }

    public VendorRegistration(String fullName, String phoneNumber, String shopName, String taxCode) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.shopName = shopName;
        this.taxCode = taxCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }
}