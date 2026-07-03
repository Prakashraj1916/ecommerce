package com.example.dto;

public class WishListRequest {
    private int productId;

    public WishListRequest(int productId) {
        this.productId = productId;
    }
    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }
    public WishListRequest(){
    }
}
