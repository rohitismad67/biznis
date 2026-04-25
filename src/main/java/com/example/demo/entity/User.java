package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "users")
@Getter @Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String phoneNumber;
    private String passwordHash;
    @Enumerated(EnumType.STRING)
    private Role role;
    private boolean isVerified;
    private OffsetDateTime deletedAt;
    private OffsetDateTime createdAt = OffsetDateTime.now();

    public enum Role { USER, ADMIN }
}
