package com.paulohenrique.audit.infrastructure.adapters.in.dto;

import lombok.Data;

@Data
public class OrderItemDTO {
    private Long sku;
    private Integer amount;
}