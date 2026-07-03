package com.example.entity;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class SellerProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int SellerProfileId;
    private String shopName;
    private String location;
    private String gstNumber;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "SellerProfile")
    private List<Product> products;


    public SellerProfile(int sellerProfileId, String shopName, String location, String gstNumber, User user, List<Product> products) {
        SellerProfileId = sellerProfileId;
        this.shopName = shopName;
        this.location = location;
        this.gstNumber = gstNumber;
        this.user = user;
        this.products = products;
    }

    public int getSellerProfileId() {
        return SellerProfileId;
    }

    public void setSellerProfileId(int sellerProfileId) {
        SellerProfileId = sellerProfileId;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public SellerProfile(){

    }
}
