package com.paulohenrique.audit.application.ports.in;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DeadLetterCommand {
    private final String queueName;
    private final String rawPayload;
    private final int totalItems;
}