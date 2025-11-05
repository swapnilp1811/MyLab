package com.clinic.lab.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderRequest {
    private Long patientId;
    private String sampleType; // optional
    private List<OrderItemCreate> items;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class OrderItemCreate {
        private Long testId;
    }
}