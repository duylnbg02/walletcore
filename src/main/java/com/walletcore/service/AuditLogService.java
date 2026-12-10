package com.walletcore.service;

import com.walletcore.dto.request.AuditLogRequest;

public interface AuditLogService {

    void saveLog(AuditLogRequest request);
}