package com.clinic.lab.controller;

import com.clinic.lab.dto.*;
import com.clinic.lab.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService svc;

    @GetMapping
    public List<OrderDto> list() {
        return svc.list();
    }

    @PostMapping
    public OrderDto create(@RequestBody CreateOrderRequest req) {
        return svc.create(req);
    }
}