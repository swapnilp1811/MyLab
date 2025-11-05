package com.clinic.lab.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportDto {
    private Long id;
    private String code;
    private Long patientId;
    private String status;
    private LocalDateTime approvedAt;
    private List<ReportResultDto> results;
}