package com.prafullsingh.lovable_clone.dto.project;

import com.prafullsingh.lovable_clone.dto.auth.UserProfileResponse;

import java.time.Instant;

public record ProjectResponse(String name, Long id, Instant createdAt, Instant updateAt, UserProfileResponse owner) {
}
