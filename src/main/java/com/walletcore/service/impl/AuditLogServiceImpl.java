package com.walletcore.service.impl;

import com.walletcore.dto.request.AuditLogRequest;
import com.walletcore.entity.AuditLog;
import com.walletcore.repository.AuditLogRepository;
import com.walletcore.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveLog(AuditLogRequest request) {

        AuditLog log = new AuditLog();

        log.setUserId(request.getUserId());
        log.setAction(request.getAction());
        log.setStatus(request.getStatus());
        log.setDescription(request.getDescription());
        log.setIpAddress(request.getIpAddress());
        log.setExecutionTime(request.getExecutionTime());
        log.setCreatedAt(Instant.now());

        auditLogRepository.save(log);
    }
}