package com.example.entity;

import jakarta.persistence.*;

@Entity
public class User {
    @Id
    @GeneratedValue
    private int id;
    private String name;
    private String email;
    private String password;
    private String Phone;
    private String address;

    @Enumerated(EnumType.STRING)
    private Role role;
    @OneToOne(cascade = CascadeType.ALL)
    private SellerProfile sellerProfile;
    @OneToMany(cascade = CascadeType.ALL)
    private Cart cart;
    @OneToMany(cascade = CascadeType.ALL)
    private WishList wishList;
    @OneToMany(cascade = CascadeType.ALL)
    private Order order;

    public User(int id, String name, String email, String password, String phone, String address, Role role, SellerProfile sellerProfile, Cart cart, WishList wishList, Order order) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        Phone = phone;
        this.address = address;
        this.role = role;
        this.sellerProfile = sellerProfile;
        this.cart = cart;
        this.wishList = wishList;
        this.order = order;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public SellerProfile getSellerProfile() {
        return sellerProfile;
    }

    public void setSellerProfile(SellerProfile sellerProfile) {
        this.sellerProfile = sellerProfile;
    }

    public WishList getWishList() {
        return wishList;
    }

    public void setWishList(WishList wishList) {
        this.wishList = wishList;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public User(){

    }
}