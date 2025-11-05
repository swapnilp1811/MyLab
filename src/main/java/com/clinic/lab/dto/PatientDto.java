package com.clinic.lab.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDto {
    private Long id;
    private String code;
    private String firstName;
    private String lastName;
    private String gender;
    private String phone;
    private LocalDate dob;
}