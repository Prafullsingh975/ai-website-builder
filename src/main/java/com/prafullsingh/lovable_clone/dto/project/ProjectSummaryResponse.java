package com.prafullsingh.lovable_clone.dto.project;

import java.time.Instant;

public record ProjectSummaryResponse(String projectName, Long id, Instant createdAt,Instant updatedAt) {
}
