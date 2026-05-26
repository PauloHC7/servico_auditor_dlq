package com.paulohenrique.audit.application.services;

import com.paulohenrique.audit.application.ports.out.SaveAuditLogPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public ProcessDeadLetterService processDeadLetterService(SaveAuditLogPort saveAuditLogPort) {
        return new ProcessDeadLetterService(saveAuditLogPort);
    }
}