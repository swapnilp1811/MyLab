package com.clinic.lab.controller;
import com.clinic.lab.dto.*; import com.clinic.lab.service.ReportService; import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/reports") @RequiredArgsConstructor
public class ReportController {
  private final ReportService svc;

  @GetMapping("/{id}")
  public ReportDto get(@PathVariable Long id){ return svc.get(id); }

  @GetMapping("/{id}/edit")
  public ReportEditDto edit(@PathVariable Long id){ return svc.getEdit(id); }

  @PutMapping("/{id}")
  public ReportDto save(@PathVariable Long id, @RequestBody UpdateReportRequest req){ return svc.saveValues(id, req); }

  @PostMapping("/{id}/approve")
  public ReportDto approve(@PathVariable Long id){ return svc.approve(id); }
}
