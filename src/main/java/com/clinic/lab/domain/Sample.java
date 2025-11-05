package com.clinic.lab.domain;

import com.clinic.lab.domain.enums.SampleType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sample")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class Sample extends BaseEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id")
    private TestOrder order;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private SampleType type;

    @Column(length = 64)
    private String sampleCode; // barcode/QR code value

    private LocalDateTime collectedAt;
    private LocalDateTime receivedAt;

    @Column(length = 256)
    private String collectedBy; // phlebotomist/tech name
}