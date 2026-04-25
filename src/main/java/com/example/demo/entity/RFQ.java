package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "rfq")
@Getter @Setter
public class RFQ {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long creatorId;
    private Long productId;
    @Enumerated(EnumType.STRING)
    private TradeType tradeType;
    private BigDecimal quantity;
    private BigDecimal targetPrice;
    private String locationCity;
    @Enumerated(EnumType.STRING)
    private Status status;
    private OffsetDateTime deletedAt;
    private OffsetDateTime createdAt = OffsetDateTime.now();

    public enum TradeType { BUY, SELL }
    public enum Status { OPEN, CLOSED }
}
