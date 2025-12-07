package com.prafullsingh.lovable_clone.service;

import com.prafullsingh.lovable_clone.dto.auth.AuthResponse;
import com.prafullsingh.lovable_clone.dto.auth.LoginRequest;
import com.prafullsingh.lovable_clone.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
