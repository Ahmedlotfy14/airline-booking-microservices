package com.ahmed.service;

import com.ahmed.payload.dto.UserDTO;

import com.ahmed.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse login( String email , String password) throws Exception;
    AuthResponse signup(UserDTO req) throws Exception;
}
