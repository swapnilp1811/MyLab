package com.clinic.lab.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lab_test", indexes = {
        @Index(name = "idx_lab_test_code", columnList = "code", unique = true),
        @Index(name = "idx_lab_test_name", columnList = "name")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LaboratoryTest extends BaseEntity {
    @Column(nullable = false, unique = true, length = 64)
    private String code; // e.g., CBC, FBS

    @Column(nullable = false, length = 256)
    private String name;

    @Column(length = 1024)
    private String description;

    @Column(precision = 10, scale = 2)
    private BigDecimal listPrice; // default price

    @Column
    private Integer tatHours; // turn-around time in hours

    @OneToMany(mappedBy = "test", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<TestParameter> parameters = new ArrayList<>();
}