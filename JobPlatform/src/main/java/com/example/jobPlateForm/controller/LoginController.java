package com.example.jobPlateForm.controller;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.example.jobPlateForm.dto.UserLoginDto;
import com.example.jobPlateForm.securityConfig.JwtUtil;
import com.example.jobPlateForm.service.EmailService;
import com.example.jobPlateForm.serviceImplementation.UserDetailsServiceImpl;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsServiceImpl usersDetailServiceImpl;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private EmailService emailService;

    private final Map<String, String> otpStorage =
            new ConcurrentHashMap<>();

    // LOGIN API
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestBody UserLoginDto request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails userDetails =
                usersDetailServiceImpl.loadUserByUsername(
                        request.getEmail()
                );

        String token = jwtUtil.generateToken(userDetails);

        Map<String, Object> response = new HashMap<>();

        response.put("token", token);

        response.put("roles",
                userDetails.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList()
        );

        response.put("email", userDetails.getUsername());

        return ResponseEntity.ok(response);
    }


    // SEND OTP
    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(
            @RequestBody Map<String, String> req) {

        String email = req.get("email");

        if (email == null || email.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Email is required");
        }

        String otp = String.valueOf(
                new SecureRandom().nextInt(900000) + 100000
        );

        try {

            emailService.sendOtp(email, otp);
            otpStorage.put(email, otp);

            return ResponseEntity.ok("OTP sent successfully");

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR
            ).body("Failed to send OTP");
        }
    }


    // VERIFY OTP
    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(
            @RequestBody Map<String, String> req) {

        String email = req.get("email");
        String otp = req.get("otp");

        String storedOtp = otpStorage.get(email);

        if (storedOtp == null) {
            return ResponseEntity.badRequest()
                    .body("No OTP found. Please request again.");
        }

        if (!storedOtp.equals(otp)) {
            return ResponseEntity.badRequest()
                    .body("Invalid OTP");
        }

        otpStorage.remove(email);

        return ResponseEntity.ok("OTP verified successfully");
    }


    // RESET PASSWORD
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @RequestBody Map<String, String> request) {

        String email = request.get("email");
        String newPassword = request.get("newPassword");

        if (email == null || newPassword == null
                || newPassword.length() < 8) {

            return ResponseEntity.badRequest()
                    .body("Valid email and password of at least 8 characters are required");
        }

        usersDetailServiceImpl.resetPassword(email, newPassword);

        return ResponseEntity.ok("Password reset successful");
    }
}
