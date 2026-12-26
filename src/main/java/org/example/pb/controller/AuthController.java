package org.example.pb.controller;


import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.example.pb.dtos.User.LoginResponseDto;
import org.example.pb.dtos.User.UserLoginDto;
import org.example.pb.dtos.User.UserRequestDto;
import org.example.pb.dtos.User.UserResponseDto;
import org.example.pb.services.Auth.AuthService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;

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
    public ResponseEntity<LoginResponseDto> LoginUser(@Valid @RequestBody UserLoginDto userLoginDto, HttpServletResponse response){
        LoginResponseDto tokens=authService.loginUser(userLoginDto);
        ResponseCookie accessCookie = ResponseCookie.from("accessToken", tokens.getAccessToken())
                .httpOnly(true)       // Prevents JavaScript (XSS) from reading the cookie
                .secure(false)        // Set to true in production (HTTPS only)
                .path("/")            // Sent on all routes
                .maxAge(Duration.ofDays(30)) // Match your JWT expiration
                .sameSite("Lax")      // Use "None" (+ secure=true) if frontend & backend are on different domains
                .build();

        // 3. Create Refresh Token Cookie
        ResponseCookie refreshCookie = ResponseCookie.from("refreshToken", tokens.getRefreshToken())
                .httpOnly(true)
                .secure(false)        // Set to true in production (HTTPS only)
                .path("/api/auth/refresh-token") // Restrict refresh token so it's only sent to the refresh endpoint
                .maxAge(Duration.ofDays(30))
                .sameSite("Lax")
                .build();

        // 4. Attach both cookies to the response headers
        response.addHeader(HttpHeaders.SET_COOKIE, accessCookie.toString());
        response.addHeader(HttpHeaders.SET_COOKIE, refreshCookie.toString());
        return ResponseEntity.status(HttpStatus.OK).body(tokens);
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
