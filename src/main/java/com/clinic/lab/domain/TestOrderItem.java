package com.clinic.lab.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "test_order_item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestOrderItem extends BaseEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id")
    private TestOrder order;

    @ManyToOne(optional = false)
    @JoinColumn(name = "lab_test_id")
    private LaboratoryTest test;

    @Column(precision = 12, scale = 2)
    private BigDecimal price; // snapshot of price at ordering time

    @Column
    private Integer quantity; // usually 1

    @Column
    private Integer sortOrder;

    // 1-1 report per ordered test (common in labs)
    @OneToOne(mappedBy = "orderItem", cascade = CascadeType.ALL, orphanRemoval = true)
    private TestReport report;
}