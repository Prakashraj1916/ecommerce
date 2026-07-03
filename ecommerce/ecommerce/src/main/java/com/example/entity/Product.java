package com.example.entity;

import jakarta.persistence.*;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productid;
    private String productname;
    private String category;
    private int price;
    private int quantity;
    private String image;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SellerProfile_id")
    private SellerProfile sellerProfile;

    public Product(int productid, String productname, String category, int price, int quantity, String image, SellerProfile sellerProfile) {
        this.productid = productid;
        this.productname = productname;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.image = image;
        this.sellerProfile = sellerProfile;
    }

    public int getProductid() {
        return productid;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public SellerProfile getSellerProfile() {
        return sellerProfile;
    }

    public void setSellerProfile(SellerProfile sellerProfile) {
        this.sellerProfile = sellerProfile;
    }
    public Product(){

    }
}
