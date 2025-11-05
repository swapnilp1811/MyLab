package com.clinic.lab.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabTestDto {
    private Long id;
    private String code;
    private String name;
    private String type;
    private Integer tatHours;
    private BigDecimal price;
    private List<TestParameterDto> parameters;
}