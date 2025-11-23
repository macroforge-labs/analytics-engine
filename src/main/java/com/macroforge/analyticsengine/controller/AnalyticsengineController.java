package com.macroforge.analyticsengine.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.analyticsengine.client.IngestionpipelineClient;
@RestController
@RequestMapping("/analyticsengine")
public class AnalyticsengineController {
    private final IngestionpipelineClient ingestionpipelineClient;
    public AnalyticsengineController(IngestionpipelineClient ingestionpipelineClient) {
        this.ingestionpipelineClient = ingestionpipelineClient;
    }

    @GetMapping("/{id}")
    public String getAnalyticsengine(@PathVariable String id) {
        String ingestionpipelineData = ingestionpipelineClient.fetchIngestionpipeline(id);        return "analytics-engine data for ID: " + id;
    }
}
