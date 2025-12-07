package com.prafullsingh.lovable_clone.service.impl;

import com.prafullsingh.lovable_clone.controller.UsageController;
import com.prafullsingh.lovable_clone.dto.subscription.PlanLimitsResponse;
import com.prafullsingh.lovable_clone.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageController getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}
