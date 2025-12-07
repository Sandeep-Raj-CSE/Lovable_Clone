package LovableProject.LearningProject.service;

import LovableProject.LearningProject.dto.subscriptions.PlanResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PlanServices {
    List<PlanResponse> getAllActivePlans();
}
