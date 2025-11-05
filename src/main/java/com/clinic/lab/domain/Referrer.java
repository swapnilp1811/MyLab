package com.clinic.lab.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "referrer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class Referrer extends BaseEntity { // doctor/clinic sending patient
    @Column(nullable = false, length = 128)
    private String name;

    @Column(length = 128)
    private String clinicName;

    @Embedded
    private Address address;

    @Embedded
    private ContactInfo contact;
}