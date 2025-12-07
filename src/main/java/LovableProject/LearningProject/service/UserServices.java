package LovableProject.LearningProject.service;

import LovableProject.LearningProject.dto.AuthDTO.userProfileResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;


@Service
public interface UserServices {
    userProfileResponse getProfile(Long userId);

}
