package com.clinic.lab.domain;

import com.clinic.lab.domain.enums.Units;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "test_result")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestResult extends BaseEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = "report_id")
    private TestReport report;

    // Link back to catalog parameter for metadata
    @ManyToOne(optional = false)
    @JoinColumn(name = "parameter_id")
    private TestParameter parameter;

    @Column(length = 64)
    private String valueText; // for textual/qualitative results (e.g., Positive/Negative)

    @Column(precision = 12, scale = 3)
    private BigDecimal valueNumeric; // for quantitative results

    @Enumerated(EnumType.STRING)
    @Column(length = 32)
    private Units unitsOverride; // if units differ from parameter's default

    @Column(length = 512)
    private String remarks; // e.g., haemolysed sample

    public Units getEffectiveUnits() {
        return (unitsOverride != null) ? unitsOverride : parameter.getUnits();
    }

    public void setEffectiveUnits(Units unitsOverride) {
        this.unitsOverride = unitsOverride;
    }
}