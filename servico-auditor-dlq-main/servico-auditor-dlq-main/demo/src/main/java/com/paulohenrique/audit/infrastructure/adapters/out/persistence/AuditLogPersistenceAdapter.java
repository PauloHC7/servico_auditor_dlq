package com.paulohenrique.audit.infrastructure.adapters.out.persistence;

import com.paulohenrique.audit.domain.bo.AuditLog;
import com.paulohenrique.audit.application.ports.out.SaveAuditLogPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditLogPersistenceAdapter implements SaveAuditLogPort {

    private final AuditLogRepository repository;

    @Override
    public void save(AuditLog auditLog) {
        AuditLogJpaEntity entity = new AuditLogJpaEntity();
        entity.setErrorId(auditLog.getErrorId());
        entity.setQueueName(auditLog.getQueueName());
        entity.setPayload(auditLog.getPayload());
        entity.setTimestamp(auditLog.getTimestamp());
        entity.setStatus(auditLog.getStatus());
        entity.setSeverity(auditLog.getSeverity());

        repository.save(entity);
    }
}