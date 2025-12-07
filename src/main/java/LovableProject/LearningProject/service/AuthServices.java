package LovableProject.LearningProject.service;

import LovableProject.LearningProject.dto.AuthDTO.AuthResponse;
import LovableProject.LearningProject.dto.AuthDTO.LoginRequest;
import LovableProject.LearningProject.dto.AuthDTO.SignupRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public interface AuthServices {
     AuthResponse signup(SignupRequest signupRequest);
     AuthResponse login(LoginRequest loginRequest);
}
