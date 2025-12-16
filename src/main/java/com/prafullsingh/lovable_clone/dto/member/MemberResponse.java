package com.prafullsingh.lovable_clone.dto.member;

import com.prafullsingh.lovable_clone.enums.ProjectRole;

import java.time.Instant;

public record
MemberResponse(
        Long userId,
        String email,
        String name,
        String avatarUrl,
        ProjectRole projectRole,
        Instant invitedAt
) {
}
