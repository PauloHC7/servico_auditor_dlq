package com.paulohenrique.audit.application.services;

import com.paulohenrique.audit.domain.bo.AuditLog;
import com.paulohenrique.audit.application.ports.in.DeadLetterCommand;
import com.paulohenrique.audit.application.ports.in.ProcessDeadLetterUseCase;
import com.paulohenrique.audit.application.ports.out.SaveAuditLogPort;

import java.time.LocalDateTime;
import java.util.UUID;

public class ProcessDeadLetterService implements ProcessDeadLetterUseCase {

    private final SaveAuditLogPort saveAuditLogPort;

    public ProcessDeadLetterService(SaveAuditLogPort saveAuditLogPort) {
        this.saveAuditLogPort = saveAuditLogPort;
    }

    @Override
    public void process(DeadLetterCommand command) {
        String severity = calculateSeverity(command.getTotalItems());

        AuditLog auditLog = new AuditLog();
        auditLog.setErrorId(UUID.randomUUID());
        auditLog.setQueueName(command.getQueueName());
        auditLog.setPayload(command.getRawPayload());
        auditLog.setTimestamp(LocalDateTime.now());
        auditLog.setStatus("Pending_Analisys");
        auditLog.setSeverity(severity);

        saveAuditLogPort.save(auditLog);
    }

    private String calculateSeverity(int totalItems) {
        if (totalItems > 100) return "High";
        if (totalItems >= 50) return "Medium";
        return "Low";
    }
}