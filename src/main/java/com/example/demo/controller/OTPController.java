package com.example.demo.controller;

import com.example.demo.service.OTPVerificationService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otp")
@RequiredArgsConstructor
public class OTPController {

    private final OTPVerificationService otpService;

    @PostMapping("/send")

    public String sendOtp(@RequestParam String phoneNumber) {
        otpService.generateAndSendOtp(phoneNumber);
        return "OTP sent successfully";
    }

    @PostMapping("/verify")

    public boolean verifyOtp(@RequestParam String phoneNumber, @RequestParam String otp) {
        return otpService.verifyOtp(phoneNumber, otp);
    }
}
