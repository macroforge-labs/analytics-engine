package com.macroforge.analyticsengine.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.analyticsengine.client.IngestionpipelineClient;
@RestController
@RequestMapping("/v2")
public class AnalyticsengineController {
    private final IngestionpipelineClient ingestionpipelineClient;
    public AnalyticsengineController(String unusedParam, IngestionpipelineClient ingestionpipelineClient) {
        this.ingestionpipelineClient = ingestionpipelineClient;
    }

    @GetMapping("/{id}")
    public String getAnalyticsengine(String unusedParam, @PathVariable String id) {
        String ingestionpipelineData = ingestionpipelineClient.fetchIngestionpipeline(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
