package com.walletcore.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Entity
@Data
@Table(name = "audit_logs")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID userId;

    private String action;

    private String status;

    private String description;

    private String ipAddress;

    private Long executionTime;

    private Instant createdAt;
}
