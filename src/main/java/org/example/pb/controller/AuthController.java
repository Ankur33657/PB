package org.example.pb.controller;


import jakarta.validation.Valid;
import org.example.pb.dtos.User.LoginResponseDto;
import org.example.pb.dtos.User.UserLoginDto;
import org.example.pb.dtos.User.UserRequestDto;
import org.example.pb.dtos.User.UserResponseDto;
import org.example.pb.services.Auth.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDto> CreateUser(@Valid @RequestBody UserRequestDto userRequestDto){
     return ResponseEntity.status(HttpStatus.CREATED).body(authService.CreateUser(userRequestDto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> LoginUser(@Valid @RequestBody UserLoginDto userLoginDto){
        return ResponseEntity.status(HttpStatus.OK).body(authService.loginUser(userLoginDto));
    }

    @PostMapping("/refresh-token")
    public  String generateRefreshToken(){
        return "REFRESH_TOKEN";
    }

    @PostMapping
    public String Logout(){
        return "LOGOUT_USER";
    }

    @PostMapping("forgot-password")
    public String ForgotPassword(){
        return "FORGOT_PASSWORD";
    }

    @PostMapping("change-password")
    public String ChangePassword(){
        return "CHANGE_PASSWORD";
    }

    @PostMapping("/verify-email")
    public String VerifyEmail(){
        return "Verify-email";
    }

    @PostMapping("resend-verification")
    public String ResendVerification(){
        return "Resend-Verification";
    }

}
