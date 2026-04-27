package com.session09_bai4.model;

public class RegistrationForm {
    // Bước 1: Thông tin cá nhân
    private String fullName;
    private String idCardNumber; // CMND/CCCD
    private String phoneNumber;
    private String email;
    
    // Bước 2: Thông tin gian hàng
    private String shopName;
    private String shopAddress;
    private String taxCode;
    private String businessCategory;

    public RegistrationForm() {
    }

    // Getters and Setters cho Bước 1
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getIdCardNumber() { return idCardNumber; }
    public void setIdCardNumber(String idCardNumber) { this.idCardNumber = idCardNumber; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Getters and Setters cho Bước 2
    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getShopAddress() { return shopAddress; }
    public void setShopAddress(String shopAddress) { this.shopAddress = shopAddress; }

    public String getTaxCode() { return taxCode; }
    public void setTaxCode(String taxCode) { this.taxCode = taxCode; }

    public String getBusinessCategory() { return businessCategory; }
    public void setBusinessCategory(String businessCategory) { this.businessCategory = businessCategory; }
}
