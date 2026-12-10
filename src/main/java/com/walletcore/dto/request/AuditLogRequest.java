package com.walletcore.dto.request;

import lombok.Data;
import java.util.UUID;

@Data
public class AuditLogRequest {

    private UUID userId;

    private String action;

    private String status;

    private String description;

    private String ipAddress;

    private Long executionTime;
}