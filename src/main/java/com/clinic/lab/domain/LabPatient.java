package com.clinic.lab.domain;

import com.clinic.lab.domain.enums.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "lab_patient", indexes = {
        @Index(name = "idx_patient_code", columnList = "patientCode", unique = true),
        @Index(name = "idx_patient_name", columnList = "firstName,lastName")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabPatient extends BaseEntity {
    @Column(nullable = false, unique = true, length = 32)
    private String patientCode; // human friendly code, e.g., P2025-00001

    @Column(nullable = false, length = 64)
    private String firstName;

    @Column(length = 64)
    private String middleName;

    @Column(length = 64)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(length = 16)
    private Gender gender;

    private LocalDate dateOfBirth;

    @Embedded
    private Address address;

    @Embedded
    private ContactInfo contact;

    public Integer getAge() {
        return (dateOfBirth == null) ? null : LocalDate.now().getYear() - dateOfBirth.getYear();
    }
}