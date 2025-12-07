package LovableProject.LearningProject.service;

import LovableProject.LearningProject.dto.subscriptions.PlanLimitsResponse;
import LovableProject.LearningProject.dto.subscriptions.UsageTodayResponse;
import org.springframework.stereotype.Service;


@Service
public interface UsageServices {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
