package com.example.demo.service;

import com.example.demo.entity.OTPVerification;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.OTPVerificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OTPVerificationService {

    private final OTPVerificationRepository otpRepository;
    private final RestTemplate restTemplate = new RestTemplate();
    private final String WHATSAPP_SIDE_CAR_URL = "http://localhost:3001/send-otp";

    @Transactional
    public void generateAndSendOtp(String phoneNumber) {
        // 1. Generate 6-digit OTP
        String otp = String.format("%06d", new Random().nextInt(1000000));

        // 2. Save to database
        OTPVerification entry = new OTPVerification();
        entry.setPhoneNumber(phoneNumber);
        entry.setOtpCode(otp);
        entry.setExpiryAt(OffsetDateTime.now().plusMinutes(5));
        entry.setUsed(false);
        otpRepository.save(entry);

        // 3. Prepare payload for Node.js
        Map<String, String> request = new HashMap<>();
        request.put("phoneNumber", "+91" + phoneNumber);
        request.put("message", "Your OTP is: " + otp);

        // 4. Send via sidecar
        try {
            restTemplate.postForObject(WHATSAPP_SIDE_CAR_URL, request, String.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send OTP via WhatsApp: " + e.getMessage());
        }
    }

    @Transactional
    public boolean verifyOtp(String phoneNumber, String providedOtp) {
        OTPVerification entry = otpRepository.findByPhoneNumberOrderByExpiryAtDesc(phoneNumber)
                .orElseThrow(() -> new ResourceNotFoundException("No OTP request found for this phone number."));

        if (entry.isUsed()) {
            throw new BadRequestException("OTP already used.");
        }

        if (entry.getOtpCode().equals(providedOtp) && entry.getExpiryAt().isAfter(OffsetDateTime.now())) {
            entry.setUsed(true);
            otpRepository.save(entry);
            return true;
        }

        return false;
    }
}
