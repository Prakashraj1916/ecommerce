package com.example.dto;

public class ProductResponse {
    private int productId;
    private String shopName;
    private String productName;
    private String category;
    private String image;
    private int price;
    private int quantity;

    public ProductResponse(int productId, String shopName, String productName, String category, String image, int price, int quantity) {
        this.productId = productId;
        this.shopName = shopName;
        this.productName = productName;
        this.category = category;
        this.image = image;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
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
    public ProductResponse()
    {

    }
}
