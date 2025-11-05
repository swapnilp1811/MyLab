package com.clinic.lab.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResultDto {
    private String parameter;
    private String units;
    private BigDecimal valueNumeric;
    private String valueText;
    private String ref;
}