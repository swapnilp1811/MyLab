package com.clinic.lab.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDto {
    private Long id;
    private String code;
    private Long patientId;
    private LocalDateTime orderedAt;
    private List<OrderItemDto> items;
}