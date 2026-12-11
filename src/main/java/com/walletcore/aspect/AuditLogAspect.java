package com.walletcore.aspect;

import com.walletcore.annotation.AuditLog;
import com.walletcore.dto.request.AuditLogRequest;
import com.walletcore.entity.User;
import com.walletcore.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
@Order(1)
public class AuditLogAspect {

    private final AuditLogService auditLogService;

    @Around("@annotation(auditLog)")
    public Object around( ProceedingJoinPoint joinPoint, AuditLog auditLog) throws Throwable {
        long startTime = System.nanoTime();

        UUID userId = getCurrentUserId();
        String ipAddress = getIpAddress();

        String status = "FAILED";
        String description = "Thao tác không thành công";

        try {
            Object result = joinPoint.proceed();

            status = "SUCCESS";
            description = "Đã hoàn tất thao tác";

            return result;

        } catch (Throwable ex) {
            if (ex instanceof ResponseStatusException exception
                    && exception.getReason() != null
                    && !exception.getReason().isBlank()) {
                description = exception.getReason();
            } else {
                description = ex.getClass().getSimpleName();
            }
            throw ex;
        } finally {
            long executionTime =
                    (System.nanoTime() - startTime) / 1_000_000;

            try {
                AuditLogRequest request = new AuditLogRequest();

                request.setUserId(userId);
                request.setAction(auditLog.action());
                request.setStatus(status);
                request.setDescription(description);
                request.setIpAddress(ipAddress);
                request.setExecutionTime(executionTime);

                auditLogService.saveLog(request);
            } catch (Exception ex) {
                log.error("Không thể lưu log");
            }
        }
    }

    private UUID getCurrentUserId() {
        Authentication authentication =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        if (authentication != null
                && authentication.getPrincipal() instanceof User user) {
            return user.getId();
        }

        return null;
    }

    private String getIpAddress() {
        if (RequestContextHolder.getRequestAttributes()
                instanceof ServletRequestAttributes attributes) {

            return attributes.getRequest().getRemoteAddr();
        }

        return null;
    }
}
