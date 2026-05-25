package com.osf.analytics.controller;

import com.osf.analytics.model.ProjectMetric;
import com.osf.analytics.service.TaskEventListenerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final TaskEventListenerService analyticsService;

    public AnalyticsController(TaskEventListenerService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/projects")
    public ResponseEntity<Map<Long, ProjectMetric>> getAllMetrics() {
        return ResponseEntity.ok(analyticsService.getMetrics());
    }
}
