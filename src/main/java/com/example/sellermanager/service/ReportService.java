package com.example.sellermanager.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sellermanager.repository.OrderRepository;

@Service
public class ReportService {
    @Autowired OrderRepository repo;

    public List<Object[]> chartA() {
        return repo.hourlyOrders(
            LocalDate.now().atTime(8,0),
            LocalDate.now().plusDays(1).atTime(5,0)
        );
    }

    public List<Object[]> chartB() {
        return repo.newCustomersLast7Days();
    }

    public List<Object[]> chartC() {
        return repo.monthlySales();
    }
}


