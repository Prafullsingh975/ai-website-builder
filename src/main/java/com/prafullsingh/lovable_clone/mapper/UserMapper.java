package com.prafullsingh.lovable_clone.mapper;

import com.prafullsingh.lovable_clone.dto.auth.SignupRequest;
import com.prafullsingh.lovable_clone.dto.auth.UserProfileResponse;
import com.prafullsingh.lovable_clone.entity.User;

public interface UserMapper {
    User toEntity(SignupRequest signupRequest);

    UserProfileResponse toUserProfileResponse(User user);
}
