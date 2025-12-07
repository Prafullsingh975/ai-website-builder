package com.prafullsingh.lovable_clone.dto.member;

import com.prafullsingh.lovable_clone.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
