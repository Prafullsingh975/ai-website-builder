package com.prafullsingh.lovable_clone.service;

import com.prafullsingh.lovable_clone.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
