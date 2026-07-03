package com.example.dto;

public class OrderRequest {
    private int orderId;
    private int quantity;

    public OrderRequest(int orderId, int quantity) {
        this.orderId = orderId;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public OrderRequest(){

    }
}
