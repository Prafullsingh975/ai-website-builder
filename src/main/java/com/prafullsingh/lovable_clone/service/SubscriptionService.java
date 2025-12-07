package com.prafullsingh.lovable_clone.service;

import com.prafullsingh.lovable_clone.dto.subscription.CheckoutRequest;
import com.prafullsingh.lovable_clone.dto.subscription.CheckoutResponse;
import com.prafullsingh.lovable_clone.dto.subscription.PortalResponse;
import com.prafullsingh.lovable_clone.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
