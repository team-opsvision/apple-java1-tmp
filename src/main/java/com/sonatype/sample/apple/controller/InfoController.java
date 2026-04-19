package com.sonatype.sample.apple.controller;

import com.sonatype.sample.apple.service.DepRegistryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class InfoController {

    private final DepRegistryService depRegistry;

    public InfoController(DepRegistryService depRegistry) {
        this.depRegistry = depRegistry;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        return Map.of(
            "name", "apple-java1",
            "ecosystem", "Java 21",
            "framework", "Spring Boot",
            "dependencyCount", depRegistry.getAll().size()
        );
    }
}
