package com.clinic.lab.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "report_print_log")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class ReportPrintLog extends BaseEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = "report_id")
    private TestReport report;

    private LocalDateTime printedAt;

    @Embedded
    private PrintSettings usedSettings; // snapshot of settings at print time

    @Column(length = 64)
    private String printerName;

    @Column(length = 64)
    private String printedBy; // user id/username
}