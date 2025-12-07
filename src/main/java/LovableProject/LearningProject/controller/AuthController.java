package LovableProject.LearningProject.controller;


import LovableProject.LearningProject.dto.AuthDTO.AuthResponse;
import LovableProject.LearningProject.dto.AuthDTO.LoginRequest;
import LovableProject.LearningProject.dto.AuthDTO.SignupRequest;
import LovableProject.LearningProject.dto.AuthDTO.userProfileResponse;
import LovableProject.LearningProject.service.AuthServices;
import LovableProject.LearningProject.service.UserServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth/")
public class AuthController {

    private AuthServices authServices;

    private UserServices userServices;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(SignupRequest signupRequest){
        return ResponseEntity.ok(authServices.signup(signupRequest));
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse>login(LoginRequest loginRequest){
        return ResponseEntity.ok(authServices.login(loginRequest));
    }

    @GetMapping("/me")
    public ResponseEntity<userProfileResponse> getProfile(){
        Long userId = 1L;
        return ResponseEntity.ok(userServices.getProfile(userId));
    }

}
