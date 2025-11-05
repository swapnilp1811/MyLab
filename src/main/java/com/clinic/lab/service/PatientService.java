package com.clinic.lab.service;

import com.clinic.lab.domain.ContactInfo;
import com.clinic.lab.domain.LabPatient;
import com.clinic.lab.domain.enums.Gender;
import com.clinic.lab.dto.CreatePatientRequest;
import com.clinic.lab.dto.PatientDto;
import com.clinic.lab.mapper.ApiMappers;
import com.clinic.lab.repo.LabPatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {
    private final LabPatientRepository repo;
    private final CodeGeneratorService codes;

    public List<PatientDto> list(String q) {
        var list = (q == null || q.isBlank()) ? repo.findAll() : repo.search(q);
        return list.stream().map(ApiMappers::toDto).toList();
    }

    public PatientDto get(Long id) {
        var p = repo.findById(id).orElseThrow(() -> new NotFoundException("Patient not found"));
        return ApiMappers.toDto(p);
    }

    public PatientDto create(CreatePatientRequest r) {
        var p = new LabPatient();
        p.setPatientCode(codes.nextPatientCode());
        p.setFirstName(r.getFirstName());
        p.setLastName(r.getLastName());
        p.setGender(r.getGender() != null ? Gender.valueOf(r.getGender()) : null);
        p.setDateOfBirth(r.getDob());
        var c = new ContactInfo();
        c.setPhone(r.getPhone());
        c.setEmail(r.getEmail());
        p.setContact(c);
        repo.save(p);
        return ApiMappers.toDto(p);
    }
}