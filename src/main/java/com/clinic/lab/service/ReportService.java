package com.clinic.lab.service;

import com.clinic.lab.domain.TestResult;
import com.clinic.lab.domain.enums.ReportStatus;
import com.clinic.lab.domain.enums.Units;
import com.clinic.lab.dto.ReportDto;
import com.clinic.lab.dto.ReportEditDto;
import com.clinic.lab.dto.UpdateReportRequest;
import com.clinic.lab.mapper.ApiMappers;
import com.clinic.lab.repo.TestReportRepository;
import com.clinic.lab.repo.TestResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class ReportService {
    private final TestReportRepository reportRepo;
    private final TestResultRepository resultRepo;

    @Transactional(readOnly = true)
    public ReportDto get(Long id) {
        var r = reportRepo.findById(id).orElseThrow(() -> new NotFoundException("Report not found"));
        return ApiMappers.toDto(r);
    }

    @Transactional(readOnly = true)
    public ReportEditDto getEdit(Long id) {
        var r = reportRepo.findById(id).orElseThrow(() -> new NotFoundException("Report not found"));
        var item = r.getOrderItem();
        var test = item.getTest();
        var params = test.getParameters();
        var values = new ArrayList<ReportEditDto.ParamValue>();
        for (var p : params) {
            var existing = r.getResults() == null ? null :
                    r.getResults().stream().filter(tr -> tr.getParameter() != null && Objects.equals(tr.getParameter().getId(), p.getId())).findFirst().orElse(null);
            values.add(ReportEditDto.ParamValue.builder()
                    .parameterId(p.getId()).name(p.getName())
                    .units(p.getUnits() != null ? p.getUnits().name() : null)
                    .refMin(p.getRefRangeMin()).refMax(p.getRefRangeMax()).refText(p.getReferenceText())
                    .valueNumeric(existing != null ? existing.getValueNumeric() : null)
                    .valueText(existing != null ? existing.getValueText() : null)
                    .build());
        }
        return ReportEditDto.builder()
                .reportId(r.getId()).patientId(r.getPatient() != null ? r.getPatient().getId() : null)
                .testName(test.getName()).status(r.getStatus() != null ? r.getStatus().name() : null)
                .parameters(values).build();
    }

    public ReportDto saveValues(Long reportId, UpdateReportRequest req) {
        var r = reportRepo.findById(reportId).orElseThrow(() -> new NotFoundException("Report not found"));
        if (req.getItems() == null || req.getItems().isEmpty()) {
            throw new IllegalArgumentException("At least one parameter value is required");
        }
        for (var it : req.getItems()) {
            if (it.getParameterId() == null) continue;
            var opt = resultRepo.findByReportIdAndParameterId(r.getId(), it.getParameterId());
            TestResult tr = opt.orElseGet(() -> {
                var nr = new TestResult();
                nr.setReport(r);
                var pRef = r.getOrderItem().getTest().getParameters().stream().filter(p -> Objects.equals(p.getId(), it.getParameterId())).findFirst()
                        .orElseThrow(() -> new NotFoundException("Parameter not in test: " + it.getParameterId()));
                nr.setParameter(pRef);
                return nr;
            });
            tr.setValueNumeric(it.getValueNumeric());
            tr.setValueText(it.getValueText());
            if (it.getUnits() != null && !it.getUnits().isBlank()) tr.setEffectiveUnits(Units.valueOf(it.getUnits()));
            resultRepo.save(tr);
        }
        // keep as DRAFT unless explicitly approving
        if (req.isApprove()) {
            r.setStatus(ReportStatus.APPROVED);
            r.setApprovedAt(LocalDateTime.now());
        }
        reportRepo.save(r);
        return ApiMappers.toDto(r);
    }

    public ReportDto approve(Long reportId) {
        var r = reportRepo.findById(reportId).orElseThrow(() -> new NotFoundException("Report not found"));
        r.setStatus(ReportStatus.APPROVED);
        r.setApprovedAt(LocalDateTime.now());
        reportRepo.save(r);
        return ApiMappers.toDto(r);
    }
}
