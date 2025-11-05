package com.clinic.lab.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "attachment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class Attachment extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "order_id")
    private TestOrder order; // optional

    @ManyToOne
    @JoinColumn(name = "report_id")
    private TestReport report; // optional

    @Column(nullable = false, length = 256)
    private String fileName;

    @Column(nullable = false, length = 128)
    private String contentType; // e.g., application/pdf, image/png

    @Column(nullable = false, length = 512)
    private String storagePath; // where the file is stored (S3/local)

    @Column(precision = 12, scale = 0)
    private BigDecimal sizeBytes;
}