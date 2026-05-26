package com.paulohenrique.audit.infrastructure.adapters.in.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.paulohenrique.audit.application.ports.in.DeadLetterCommand;
import com.paulohenrique.audit.application.ports.in.ProcessDeadLetterUseCase;
import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import io.awspring.cloud.sqs.listener.SqsHeaders;

@Slf4j
@Component
@RequiredArgsConstructor
public class DlqListenerAdapter {

    private final ProcessDeadLetterUseCase processDeadLetterUseCase;
    private final ObjectMapper objectMapper;

    @SqsListener("${queue.order-events}")
    public void listenDlq(String rawMessage, @Header(SqsHeaders.SQS_QUEUE_NAME_HEADER) String queueName) {
        log.info("Mensagem recebida da DLQ: {}", queueName);

        try {
            OrderMessageDTO dto = objectMapper.readValue(rawMessage, OrderMessageDTO.class);

            int totalItems = 0;
            if (dto.getOrderItems() != null) {
                totalItems = dto.getOrderItems().stream()
                        .mapToInt(OrderItemDTO::getAmount)
                        .sum();
            }

            // Traduz a entrada do mundo externo para a linguagem que o Domínio entende
            DeadLetterCommand command = new DeadLetterCommand(queueName, rawMessage, totalItems);

            // Invoca o caso de uso (A Porta de Entrada)
            processDeadLetterUseCase.process(command);

            log.info("Mensagem processada com sucesso.");

        } catch (JsonProcessingException e) {
            log.error("Erro ao fazer parse do JSON na DLQ", e);
        }
    }
}
