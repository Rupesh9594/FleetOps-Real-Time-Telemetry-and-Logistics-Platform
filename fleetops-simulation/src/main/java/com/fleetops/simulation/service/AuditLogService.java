package com.fleetops.simulation.service;

import com.fleetops.simulation.entity.AuditLog;
import com.fleetops.simulation.repository.AuditLogRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(
            AuditLogRepository auditLogRepository) {

        this.auditLogRepository =
                auditLogRepository;
    }

    public void logAction(
            String username,
            String action) {

        AuditLog log =
                new AuditLog();

        log.setUsername(username);
        log.setAction(action);
        log.setTimestamp(
                LocalDateTime.now()
        );

        auditLogRepository.save(log);
    }
}