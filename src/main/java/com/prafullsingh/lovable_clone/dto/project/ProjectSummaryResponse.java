package com.prafullsingh.lovable_clone.dto.project;

import java.time.Instant;

public record ProjectSummaryResponse(String name, Long id, Instant createdAt, Instant updateAt) {
}
