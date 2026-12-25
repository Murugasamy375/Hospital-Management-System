package com.example.analytics.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.analytics.service.AnalyticsService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/patients/count")
    public long getPatientCount() {
        return analyticsService.getPatientCount();
    }

    @GetMapping("/billings/count")
    public Map<String, Long> getBillingCount() {
        return analyticsService.getBillingCount();
    }
}
