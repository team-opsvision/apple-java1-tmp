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
class DepControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void depDetailReturns200ForKnownDep() throws Exception {
        mockMvc.perform(get("/dep/jackson-databind/2.15.4"))
                .andExpect(status().isOk())
                .andExpect(view().name("dep-detail"))
                .andExpect(model().attributeExists("dep"));
    }

    @Test
    void depDetailReturns404ForUnknownDep() throws Exception {
        mockMvc.perform(get("/dep/nonexistent/0.0.0"))
                .andExpect(status().isNotFound());
    }

    @Test
    void depDetailIncludesSonatypeLink() throws Exception {
        mockMvc.perform(get("/dep/jackson-databind/2.15.4"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("sonatypeUrl",
                    "https://ossindex.sonatype.org/component/pkg%3Amaven%2Fcom.fasterxml.jackson.core%2Fjackson-databind%402.15.4"));
    }
}
