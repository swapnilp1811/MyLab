package com.clinic.lab.controller;

import com.clinic.lab.dto.CreateLabTestRequest;
import com.clinic.lab.dto.LabTestDto;
import com.clinic.lab.service.TestCatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
@RequiredArgsConstructor
public class TestController {
    private final TestCatalogService svc;

    @GetMapping
    public List<LabTestDto> list() {
        return svc.list();
    }

    @PostMapping
    public LabTestDto create(@RequestBody CreateLabTestRequest req) {
        return svc.create(req);
    }
}