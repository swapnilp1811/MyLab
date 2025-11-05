package com.clinic.lab.domain;

import com.clinic.lab.domain.enums.Units;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "lab_test_parameter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestParameter extends BaseEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = "test_id")
    private LaboratoryTest test;

    @Column(nullable = false, length = 128)
    private String name; // e.g., Hemoglobin

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private Units units;

    @Column(precision = 10, scale = 2)
    private BigDecimal refRangeMin;

    @Column(precision = 10, scale = 2)
    private BigDecimal refRangeMax;

    @Column(length = 512)
    private String referenceText; // textual ref range if needed (e.g., age/sex-specific)

    @Column
    private Integer sortOrder;
}