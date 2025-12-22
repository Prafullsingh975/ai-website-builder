package com.prafullsingh.lovable_clone.service.impl;

import com.prafullsingh.lovable_clone.dto.auth.AuthResponse;
import com.prafullsingh.lovable_clone.dto.auth.LoginRequest;
import com.prafullsingh.lovable_clone.dto.auth.SignupRequest;
import com.prafullsingh.lovable_clone.entity.User;
import com.prafullsingh.lovable_clone.error.BadRequestException;
import com.prafullsingh.lovable_clone.mapper.UserMapper;
import com.prafullsingh.lovable_clone.repository.UserRepository;
import com.prafullsingh.lovable_clone.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse signup(SignupRequest request) {
        userRepository.findByUsername(request.username()).ifPresent(user->{
            throw new BadRequestException("User with username "+request.username()+ " is already exist");
        });

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        user = userRepository.save(user);

        String token = "";
        return new AuthResponse(token,userMapper.toUserProfileResponse(user));
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
