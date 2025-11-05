package com.clinic.lab.domain;

import com.clinic.lab.domain.enums.ReportStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "test_report", indexes = {
        @Index(name = "idx_report_status", columnList = "status"),
        @Index(name = "idx_report_code", columnList = "reportCode", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestReport extends BaseEntity {
    @Column(nullable = false, unique = true, length = 32)
    private String reportCode; // e.g., R2025-00001

    @OneToOne(optional = false)
    @JoinColumn(name = "order_item_id")
    private TestOrderItem orderItem;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patient_id")
    private LabPatient patient;

    @ManyToOne
    @JoinColumn(name = "template_id")
    private ReportTemplate template; // which template used for printing

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    @Builder.Default
    private ReportStatus status = ReportStatus.DRAFT;

    private LocalDateTime reportedAt; // results entry completed
    private LocalDateTime verifiedAt; // pathologist verified
    private LocalDateTime approvedAt; // final sign-off

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<TestResult> results = new ArrayList<>();

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Attachment> attachments = new ArrayList<>(); // rendered PDFs, images, etc.
}