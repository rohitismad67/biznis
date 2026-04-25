package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "otp_verification")
@Getter
@Setter
public class OTPVerification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String phoneNumber;
    @Column(name = "otp_code")
    private String otpCode;
    private OffsetDateTime expiryAt;
    private boolean isUsed;
}
