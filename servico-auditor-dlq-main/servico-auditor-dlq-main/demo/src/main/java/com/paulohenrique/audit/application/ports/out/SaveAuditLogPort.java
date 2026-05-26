package com.paulohenrique.audit.application.ports.out;

import com.paulohenrique.audit.domain.bo.AuditLog;

public interface SaveAuditLogPort {
    void save(AuditLog auditLog);
}