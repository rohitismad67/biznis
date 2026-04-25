package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "lead_access_log")
@Getter @Setter
public class LeadAccessLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long viewerId;
    private Long rfqId;
    private OffsetDateTime viewedAt = OffsetDateTime.now();
}
