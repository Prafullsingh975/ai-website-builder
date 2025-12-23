package com.prafullsingh.lovable_clone.service.impl;

import com.prafullsingh.lovable_clone.dto.auth.UserProfileResponse;
import com.prafullsingh.lovable_clone.error.ResourceNotFoundException;
import com.prafullsingh.lovable_clone.repository.UserRepository;
import com.prafullsingh.lovable_clone.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {
    UserRepository userRepository;
    @Override
    public UserProfileResponse getProfile(Long userId) {
        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username).orElseThrow(()->new ResourceNotFoundException("User",username));
    }
}
