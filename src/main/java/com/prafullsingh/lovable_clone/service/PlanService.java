package com.prafullsingh.lovable_clone.service;

import com.prafullsingh.lovable_clone.dto.subscription.PlanResponse;

import java.util.List;

public interface PlanService {
    List<PlanResponse> gatAllActivePlans();
}
