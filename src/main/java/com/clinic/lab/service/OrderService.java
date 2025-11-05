package com.clinic.lab.service;

import com.clinic.lab.domain.TestOrder;
import com.clinic.lab.domain.TestOrderItem;
import com.clinic.lab.domain.TestReport;
import com.clinic.lab.domain.enums.OrderStatus;
import com.clinic.lab.domain.enums.ReportStatus;
import com.clinic.lab.dto.CreateOrderRequest;
import com.clinic.lab.dto.OrderDto;
import com.clinic.lab.mapper.ApiMappers;
import com.clinic.lab.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
    private final TestOrderRepository orderRepo;
    private final TestOrderItemRepository itemRepo;
    private final TestReportRepository reportRepo;
    private final LabPatientRepository patientRepo;
    private final LaboratoryTestRepository testRepo;
    private final CodeGeneratorService codes;

    public List<OrderDto> list() {
        return orderRepo.findAll().stream().map(ApiMappers::toDto).toList();
    }

    public List<OrderDto> listForPatient(Long patientId) {
        return orderRepo.findByPatient_IdOrderByOrderedAtDesc(patientId).stream().map(ApiMappers::toDto).toList();
    }

    public OrderDto create(CreateOrderRequest r) {
        var patient = patientRepo.findById(r.getPatientId()).orElseThrow(() -> new NotFoundException("Patient not found"));
        var order = new TestOrder();
        order.setOrderCode(codes.nextOrderCode());
        order.setPatient(patient);
        order.setOrderedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.DRAFT);
        var items = new ArrayList<TestOrderItem>();
        for (var itReq : r.getItems()) {
            var test = testRepo.findById(itReq.getTestId()).orElseThrow(() -> new NotFoundException("Test not found: " + itReq.getTestId()));
            var it = new TestOrderItem();
            it.setOrder(order);
            it.setTest(test);
            it.setPrice(test.getListPrice());
            it.setQuantity(1);
            items.add(it);
        }
        order.setItems(items);
        orderRepo.save(order);
        for (var it : items) {
            var rep = new TestReport();
            rep.setReportCode(codes.nextReportCode());
            rep.setOrderItem(it);
            rep.setPatient(patient);
            rep.setStatus(ReportStatus.DRAFT);
            reportRepo.save(rep);
            it.setReport(rep);
        }
        return ApiMappers.toDto(order);
    }
}