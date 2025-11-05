package com.clinic.lab.mapper;

import com.clinic.lab.domain.*;
import com.clinic.lab.dto.*;

import java.util.List;

public final class ApiMappers {
    private ApiMappers() {
    }

    public static PatientDto toDto(LabPatient p) {
        if (p == null) return null;
        return PatientDto.builder()
                .id(p.getId()).code(p.getPatientCode()).firstName(p.getFirstName()).lastName(p.getLastName())
                .gender(p.getGender() != null ? p.getGender().name() : null).phone(p.getContact() != null ? p.getContact().getPhone() : null)
                .dob(p.getDateOfBirth()).build();
    }

    public static LabTestDto toDto(LaboratoryTest t) {
        if (t == null) return null;
        String type = null;
        if (t.getDescription() != null && t.getDescription().startsWith("TYPE:"))
            type = t.getDescription().substring(5).trim();
        return LabTestDto.builder().id(t.getId()).code(t.getCode()).name(t.getName()).type(type).tatHours(t.getTatHours())
                .price(t.getListPrice()).parameters(t.getParameters() == null ? List.of() : t.getParameters().stream().map(ApiMappers::toDto).toList()).build();
    }

    public static TestParameterDto toDto(TestParameter p) {
        return TestParameterDto.builder()
                .name(p.getName()).units(p.getUnits() != null ? p.getUnits().name() : null).refMin(p.getRefRangeMin()).refMax(p.getRefRangeMax()).build();
    }

    public static OrderDto toDto(TestOrder o) {
        return OrderDto.builder().id(o.getId()).code(o.getOrderCode())
                .patientId(o.getPatient() != null ? o.getPatient().getId() : null).orderedAt(o.getOrderedAt())
                .items(o.getItems() == null ? List.of() : o.getItems().stream().map(ApiMappers::toDto).toList()).build();
    }

    public static OrderItemDto toDto(TestOrderItem it) {
        String status = null;
        Long reportId = null;
        if (it.getReport() != null) {
            status = it.getReport().getStatus() != null ? it.getReport().getStatus().name() : null;
            reportId = it.getReport().getId();
        }
        if (status == null && it.getOrder() != null && it.getOrder().getStatus() != null) {
            status = it.getOrder().getStatus().name();
        }
        return OrderItemDto.builder().id(it.getId()).testId(it.getTest() != null ? it.getTest().getId() : null).status(status).reportId(reportId).build();
    }

    public static ReportDto toDto(TestReport r) {
        return ReportDto.builder().id(r.getId()).code(r.getReportCode())
                .patientId(r.getPatient() != null ? r.getPatient().getId() : null).status(r.getStatus() != null ? r.getStatus().name() : null)
                .approvedAt(r.getApprovedAt()).results(r.getResults() == null ? List.of() : r.getResults().stream().map(ApiMappers::toDto).toList()).build();
    }

    public static ReportResultDto toDto(TestResult tr) {
        String units = tr.getEffectiveUnits() != null ? tr.getEffectiveUnits().name() : null;
        String ref = null;
        if (tr.getParameter() != null) {
            var p = tr.getParameter();
            if (p.getRefRangeMin() != null || p.getRefRangeMax() != null) {
                ref = String.format("%s - %s", p.getRefRangeMin() != null ? p.getRefRangeMin() : "", p.getRefRangeMax() != null ? p.getRefRangeMax() : "");
            } else if (p.getReferenceText() != null) {
                ref = p.getReferenceText();
            }
        }
        return ReportResultDto.builder().parameter(tr.getParameter() != null ? tr.getParameter().getName() : null).units(units).valueNumeric(tr.getValueNumeric()).valueText(tr.getValueText()).ref(ref).build();
    }
}