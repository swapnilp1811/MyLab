package com.clinic.lab.service;

import com.clinic.lab.repo.LabPatientRepository;
import com.clinic.lab.repo.TestOrderRepository;
import com.clinic.lab.repo.TestReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CodeGeneratorService {
    private final LabPatientRepository patientRepo;
    private final TestOrderRepository orderRepo;
    private final TestReportRepository reportRepo;

    public String nextPatientCode() {
        long n = patientRepo.count() + 1;
        return String.format("P%d-%05d", LocalDateTime.now().getYear(), n);
    }

    public String nextOrderCode() {
        long n = orderRepo.count() + 1;
        return String.format("O%d-%05d", LocalDateTime.now().getYear(), n);
    }

    public String nextReportCode() {
        long n = reportRepo.count() + 1;
        return String.format("R%d-%05d", LocalDateTime.now().getYear(), n);
    }
}