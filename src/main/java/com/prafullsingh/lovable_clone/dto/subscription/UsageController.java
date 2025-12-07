package com.prafullsingh.lovable_clone.dto.subscription;

public record UsageController(
        Integer tokensUsed,
        Integer tokensLimit,
        Integer previewsRunning,
        Integer previewsLimit
) {
}
