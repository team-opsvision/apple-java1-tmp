package com.sonatype.sample.apple.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sonatype.sample.apple.model.Dependency;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Service
public class DepRegistryService {

    private List<Dependency> dependencies = List.of();

    @PostConstruct
    void init() {
        try (InputStream is = new ClassPathResource("dep-registry.json").getInputStream()) {
            dependencies = new ObjectMapper().readValue(is, new TypeReference<>() {});
        } catch (IOException e) {
            throw new RuntimeException("Failed to load dep-registry.json", e);
        }
    }

    public List<Dependency> getAll() {
        return dependencies;
    }

    public Optional<Dependency> findByNameAndVersion(String name, String version) {
        return dependencies.stream()
                .filter(d -> d.name().equals(name) && d.version().equals(version))
                .findFirst();
    }

    public List<Dependency> search(String query) {
        String q = query.toLowerCase();
        return dependencies.stream()
                .filter(d -> d.name().toLowerCase().contains(q) || d.version().contains(q))
                .toList();
    }
}
