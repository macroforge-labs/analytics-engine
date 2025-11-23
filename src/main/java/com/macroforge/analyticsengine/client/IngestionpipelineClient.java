package com.macroforge.analyticsengine.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class IngestionpipelineClient {

    private final WebClient client = WebClient.create("http://ingestion-pipeline:8080");

    public String fetchIngestionpipeline(String id) {
        return client.get()
                .uri("/v2/ingestionpipeline/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
