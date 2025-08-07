package me.deblambert.tchora.features.auth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.deblambert.tchora.features.auth.dto.requests.*;
import me.deblambert.tchora.features.auth.dto.responses.ConfirmOtpResponse;
import me.deblambert.tchora.features.auth.dto.responses.ConnectUserResponse;
import me.deblambert.tchora.features.auth.dto.responses.CreateUserResponse;
import me.deblambert.tchora.features.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ConnectUserResponse> login(@Valid @RequestBody ConnectUserRequest request) {
        System.out.println("Login request: " + request);
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register/countries/{countryId}/cities/{cityId}")
    public ResponseEntity<CreateUserResponse> register(
            @PathVariable Long countryId,
            @PathVariable Long cityId,
            @Valid @RequestBody CreateUserRequest request) {
        System.out.println("Register request: " + request);
        return ResponseEntity.ok(authService.register(countryId, cityId, request));
    }

    @PostMapping("/confirm-otp")
    public ResponseEntity<ConfirmOtpResponse> confirmOtp(@Valid @RequestBody ConfirmOtpRequest request) {
        System.out.println("Confirm OTP request: " + request);
        return ResponseEntity.ok(authService.confirmOtp(request));
    }

    @PostMapping("/resend-otp")
    public ResponseEntity<Map<String, String>> confirmOtp(@Valid @RequestBody ResendOtpRequest request) {
        System.out.println("Resend OTP request: " + request);
        return ResponseEntity.ok(authService.resendOtp(request));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        System.out.println("Forgot password request: " + request);
        return ResponseEntity.ok(authService.forgotPassword(request));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        System.out.println("Reset password request: " + request);
        return ResponseEntity.ok(authService.resetPassword(request));
    }


}
