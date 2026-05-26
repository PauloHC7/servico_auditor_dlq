package com.paulohenrique.audit.infrastructure.adapters.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@Table(name = "tb_audit_log")
public class AuditLogJpaEntity {

    @Id
    private UUID errorId;
    private String queueName;

    @Column(columnDefinition = "TEXT")
    private String payload;
    private LocalDateTime timestamp;
    private String status;
    private String severity;
}