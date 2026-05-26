package com.paulohenrique.audit.application.ports.in;

public interface ProcessDeadLetterUseCase {
    void process(DeadLetterCommand command);
}