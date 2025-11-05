package com.clinic.lab.controller;

import com.clinic.lab.dto.CreatePatientRequest;
import com.clinic.lab.dto.OrderDto;
import com.clinic.lab.dto.PatientDto;
import com.clinic.lab.service.OrderService;
import com.clinic.lab.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService svc;
    private final OrderService orderSvc;

    @GetMapping
    public List<PatientDto> list(@RequestParam(value = "search", required = false) String search) {
        return svc.list(search);
    }

    @PostMapping
    public PatientDto create(@RequestBody CreatePatientRequest req) {
        return svc.create(req);
    }

    @GetMapping("/{id}")
    public PatientDto show(@PathVariable Long id) {
        return svc.get(id);
    }

    @GetMapping("/{id}/orders")
    public List<OrderDto> ordersForPatient(@PathVariable Long id) {
        return orderSvc.listForPatient(id);
    }
}