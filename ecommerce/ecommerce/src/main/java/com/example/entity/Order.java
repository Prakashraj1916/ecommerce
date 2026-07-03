package com.example.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Order
{
    @Id
    @GeneratedValue
    private int orderId;
    private int quantity;
    private int totalprice;
    private String status;
    private LocalDateTime orderDate;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    public Order(int orderId, int quantity, int totalprice, String status, LocalDateTime orderDate, Product product,User user)
    {
        this.orderId = orderId;
        this.quantity = quantity;
        this.totalprice = totalprice;
        this.status = status;
        this.orderDate = orderDate;
        this.product = product;
        this.user = user;
    }



    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getTotalprice() {
        return totalprice;
    }

    public void setTotalprice(int totalprice) {
        this.totalprice = totalprice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Order()
    {

    }
}
