package com.sonatype.sample.apple.model;

public record Dependency(
    String name,
    String version,
    String purl,
    String description,
    String homepage
) {}
