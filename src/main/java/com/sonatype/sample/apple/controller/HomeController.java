package com.sonatype.sample.apple.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sonatype.sample.apple.model.Dependency;
import com.sonatype.sample.apple.service.DepRegistryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class HomeController {

    private final DepRegistryService depRegistry;
    private final ObjectMapper objectMapper;

    public HomeController(DepRegistryService depRegistry, ObjectMapper objectMapper) {
        this.depRegistry = depRegistry;
        this.objectMapper = objectMapper;
    }

    @GetMapping("/")
    public String home(Model model) throws JsonProcessingException {
        List<Dependency> deps = depRegistry.getAll();
        model.addAttribute("deps", deps);
        model.addAttribute("depsJson", objectMapper.writeValueAsString(deps));
        model.addAttribute("appName", "apple-java1");
        model.addAttribute("ecosystem", "Java 21");
        model.addAttribute("framework", "Spring Boot");
        model.addAttribute("pageTitle", "Home");
        return "home";
    }

    @GetMapping("/api/search")
    @ResponseBody
    public List<Dependency> search(@RequestParam String q) {
        return depRegistry.search(q);
    }
}
