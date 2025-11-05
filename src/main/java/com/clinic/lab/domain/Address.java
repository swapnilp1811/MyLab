package com.clinic.lab.domain;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class Address {
    private String line1;
    private String line2;
    private String city;
    private String state;
    private String pincode;
    private String country;
}