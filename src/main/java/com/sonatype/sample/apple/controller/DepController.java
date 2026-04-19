package com.sonatype.sample.apple.controller;

import com.sonatype.sample.apple.model.Dependency;
import com.sonatype.sample.apple.service.DepRegistryService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Controller
public class DepController {

    private final DepRegistryService depRegistry;

    public DepController(DepRegistryService depRegistry) {
        this.depRegistry = depRegistry;
    }

    @GetMapping("/dep/{name}/{version}")
    public String detail(@PathVariable String name, @PathVariable String version, Model model) {
        Dependency dep = depRegistry.findByNameAndVersion(name, version)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        String sonatypeUrl = "https://ossindex.sonatype.org/component/"
                + URLEncoder.encode(dep.purl(), StandardCharsets.UTF_8);

        model.addAttribute("dep", dep);
        model.addAttribute("sonatypeUrl", sonatypeUrl);
        model.addAttribute("appName", "apple-java1");
        model.addAttribute("ecosystem", "Java 21");
        model.addAttribute("framework", "Spring Boot");
        model.addAttribute("pageTitle", dep.name());
        return "dep-detail";
    }
}
