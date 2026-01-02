package com.example.sellermanager.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sellermanager.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService service;
    @GetMapping("/hourly")
    public List<Object[]> hourlyOrders() {
        LocalDateTime start = LocalDate.now().atTime(8, 0);
        LocalDateTime end = LocalDate.now().plusDays(1).atTime(5, 0);
        return service.chartA();
    }

    @GetMapping("/new-customers")
    public List<Object[]> newCustomers() {
        return service.chartB();
    }

    @GetMapping("/monthly")
    public List<Object[]> monthly() {
        return service.chartC();
    }
}


