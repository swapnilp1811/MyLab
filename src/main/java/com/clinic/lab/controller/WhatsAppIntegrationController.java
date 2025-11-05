package com.clinic.lab.controller;

import com.clinic.lab.service.WhatsAppService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/integrations/whatsapp")
@RequiredArgsConstructor
public class WhatsAppIntegrationController {
    private final WhatsAppService svc;

    @PostMapping("/reports/{id}")
    public ResponseEntity<?> sendReport(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        Long patientId = payload.get("patientId") instanceof Number n ? n.longValue() : null;
        svc.sendReport(id, patientId);
        return ResponseEntity.ok(Map.of("ok", true, "message", "Report sent"));
    }
}