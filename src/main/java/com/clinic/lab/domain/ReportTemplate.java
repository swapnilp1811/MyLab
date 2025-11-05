package com.clinic.lab.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "report_template")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class ReportTemplate extends BaseEntity {
    @Column(nullable = false, unique = true, length = 64)
    private String templateCode; // e.g., DEFAULT_A4, SLIP_80MM

    @Column(nullable = false, length = 128)
    private String name;

    @Column(length = 2048)
    private String description;

    @Lob
    private String htmlContent; // Thymeleaf/Handlebars compatible HTML

    @Embedded
    private PrintSettings defaultSettings;
}