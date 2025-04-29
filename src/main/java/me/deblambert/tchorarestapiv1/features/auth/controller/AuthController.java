package me.deblambert.tchorarestapiv1.features.auth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.deblambert.tchorarestapiv1.features.auth.dto.requests.*;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.ConfirmOtpResponse;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.LoginResponse;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.RegisterResponse;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.ResetPasswordRequest;
import me.deblambert.tchorarestapiv1.features.auth.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        LoginResponse response = authService.login(loginRequest);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        RegisterResponse response = authService.register(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/confirm-otp")
    public ResponseEntity<ConfirmOtpResponse> confirmOtp(@Valid @RequestBody ConfirmOtpRequest request) {
        ConfirmOtpResponse response = authService.confirmOtp(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<RegisterResponse> getCurrentUser() {
        var response = authService.getCurrentUser();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/resend-otp")
    public ResponseEntity<Map<String, String>> resetOtp(@Valid @RequestBody ResendOtpRequest request) {
        var response = authService.resendOtp(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        var response = authService.forgotPassword(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        var response = authService.resetPassword(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
