package com.prafullsingh.lovable_clone.service.impl;

import com.prafullsingh.lovable_clone.dto.subscription.PlanResponse;
import com.prafullsingh.lovable_clone.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> gatAllActivePlans() {
        return List.of();
    }
}
