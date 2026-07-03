package com.example.entity;

import jakarta.persistence.*;

@Entity
public class WishList {
    @Id
    @GeneratedValue
    private int wishlistId;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private Product product;

    public WishList(int wishlistId, User user, Product product) {
        this.wishlistId = wishlistId;
        this.user = user;
        this.product = product;
    }

    public int getWishlistId() {
        return wishlistId;
    }

    public void setWishlistId(int wishlistId) {
        this.wishlistId = wishlistId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }


    public WishList(){

    }
}
