package com.example.dto;

public class ProductRequest {
    private String productName;
    private String category;
    private String image;
    private int price;
    private int quantity;

    public ProductRequest(String productName, String category, String image, int price, int quantity) {
        this.productName = productName;
        this.category = category;
        this.image = image;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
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
    public ProductRequest(){

    }
}
