package com.example.dto;

public class SellerRegisterRequest {
    private String sellerName;
    private String Email;
    private String passwoard;
    private String phone;
    private String shopName;
    private String location;
    private String gstNumber;

    public SellerRegisterRequest(String sellerName, String email, String passwoard, String phone, String shopName, String location, String gstNumber) {
        this.sellerName = sellerName;
        Email = email;
        this.passwoard = passwoard;
        this.phone = phone;
        this.shopName = shopName;
        this.location = location;
        this.gstNumber = gstNumber;
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPasswoard() {
        return passwoard;
    }

    public void setPasswoard(String passwoard) {
        this.passwoard = passwoard;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }
    public SellerRegisterRequest(String sellerName) {

    }
}
