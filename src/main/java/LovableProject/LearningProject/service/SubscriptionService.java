package LovableProject.LearningProject.service;

import LovableProject.LearningProject.dto.subscriptions.CheckoutRequest;
import LovableProject.LearningProject.dto.subscriptions.CheckoutResponse;
import LovableProject.LearningProject.dto.subscriptions.PortalResponse;
import LovableProject.LearningProject.dto.subscriptions.SubscriptionResponse;
import org.springframework.stereotype.Service;


@Service
public interface SubscriptionService {


    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
