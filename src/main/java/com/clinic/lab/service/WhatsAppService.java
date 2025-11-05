package com.clinic.lab.service;

import com.clinic.lab.repo.TestReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WhatsAppService {
    private final TestReportRepository reportRepo;

    public void sendReport(Long reportId, Long patientId) {
        var r = reportRepo.findById(reportId).orElseThrow(() -> new NotFoundException("Report not found")); /* TODO integrate WhatsApp */
    }
}