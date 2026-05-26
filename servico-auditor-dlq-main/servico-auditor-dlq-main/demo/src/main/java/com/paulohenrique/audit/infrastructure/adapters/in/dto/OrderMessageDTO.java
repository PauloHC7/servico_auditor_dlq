package com.paulohenrique.audit.infrastructure.adapters.in.dto;

import java.util.List;
import lombok.Data;

@Data
public class OrderMessageDTO {
    private String zipCode;
    private Long customerId;
    private List<OrderItemDTO> orderItems;
    private String origin;
    private String occurredAt;
}