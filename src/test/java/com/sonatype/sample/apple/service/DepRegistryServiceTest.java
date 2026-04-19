package com.sonatype.sample.apple.service;

import com.sonatype.sample.apple.model.Dependency;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class DepRegistryServiceTest {

    private DepRegistryService service;

    @BeforeEach
    void setUp() {
        service = new DepRegistryService();
        service.init();
    }

    @Test
    void loadsAllDependencies() {
        List<Dependency> all = service.getAll();
        assertThat(all).hasSizeGreaterThanOrEqualTo(20);
    }

    @Test
    void findsByExactNameAndVersion() {
        Optional<Dependency> dep = service.findByNameAndVersion("jackson-databind", "2.15.4");
        assertThat(dep).isPresent();
        assertThat(dep.get().purl()).contains("jackson-databind");
    }

    @Test
    void returnsEmptyForUnknownDep() {
        Optional<Dependency> dep = service.findByNameAndVersion("nonexistent", "0.0.0");
        assertThat(dep).isEmpty();
    }

    @Test
    void searchFiltersByName() {
        List<Dependency> results = service.search("commons");
        assertThat(results).hasSizeGreaterThanOrEqualTo(3);
        assertThat(results).allMatch(d -> d.name().toLowerCase().contains("commons"));
    }

    @Test
    void searchFiltersByVersion() {
        List<Dependency> results = service.search("2.15");
        assertThat(results).isNotEmpty();
    }

    @Test
    void searchReturnsEmptyForNoMatch() {
        List<Dependency> results = service.search("zzzznotfound");
        assertThat(results).isEmpty();
    }

    @Test
    void searchIsCaseInsensitive() {
        List<Dependency> results = service.search("JACKSON");
        assertThat(results).isNotEmpty();
    }
}
