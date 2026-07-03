package com.example.service;

import com.example.dto.LoginRequest;
import com.example.dto.SellerRegisterRequest;
import com.example.dto.UserRegisterRequest;

public interface AuthService {
    String registerUser(UserRegisterRequest userRegisterRequest);
    String registerSeller(SellerRegisterRequest sellerRegisterRequest);
    String login(LoginRequest loginRequest);

}
