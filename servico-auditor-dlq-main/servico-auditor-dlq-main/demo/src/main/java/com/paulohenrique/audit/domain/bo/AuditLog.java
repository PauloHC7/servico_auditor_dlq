package com.paulohenrique.audit.domain.bo;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class AuditLog {
    private UUID errorId;
    private String queueName;
    private String payload;
    private LocalDateTime timestamp;
    private String status;
    private String severity;
}