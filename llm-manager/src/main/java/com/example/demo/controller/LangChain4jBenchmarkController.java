package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.Lc4jAssistant;

record BenchmarkResult(String response, long durationMs) {}

@RestController
@RequestMapping("/benchmark/langchain4j")
public class LangChain4jBenchmarkController {

    private final Lc4jAssistant assistant;

    public LangChain4jBenchmarkController(Lc4jAssistant assistant) {
        this.assistant = assistant;
    }

    @GetMapping
    public BenchmarkResult run() {
        long start = System.nanoTime();
        try {
            String response = assistant.ping();
            long end = System.nanoTime();

            return new BenchmarkResult(
                    response,
                    (end - start) / 1_000_000
            );
        } catch (Exception e) {
            long end = System.nanoTime();
            return new BenchmarkResult(
                    "Error: " + e.getMessage(),
                    (end - start) / 1_000_000
            );
        }
    }
}

