package com.clinic.lab.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestParameterDto {
    private String name;
    private String units;
    private BigDecimal refMin;
    private BigDecimal refMax;
}