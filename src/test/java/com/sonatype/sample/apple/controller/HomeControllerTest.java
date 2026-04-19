package com.sonatype.sample.apple.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homePageReturns200() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"));
    }

    @Test
    void homePageContainsDeps() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("deps"))
                .andExpect(model().attributeExists("depsJson"));
    }

    @Test
    void searchApiReturnsJson() throws Exception {
        mockMvc.perform(get("/api/search").param("q", "jackson"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$[0].name").value("jackson-databind"));
    }

    @Test
    void searchApiReturnsEmptyForNoMatch() throws Exception {
        mockMvc.perform(get("/api/search").param("q", "zzzznotfound"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }
}
