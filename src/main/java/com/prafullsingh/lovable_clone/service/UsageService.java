package com.prafullsingh.lovable_clone.service;

import com.prafullsingh.lovable_clone.controller.UsageController;
import com.prafullsingh.lovable_clone.dto.subscription.PlanLimitsResponse;

public interface UsageService {
    UsageController getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
