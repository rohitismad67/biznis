package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "product")
@Getter @Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Long categoryId;
    @Enumerated(EnumType.STRING)
    private Unit unit;
    private OffsetDateTime deletedAt;

    public enum Unit { KG, MT, PCS }
}
