package com.strategy.cargo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
public class CargoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testCalculatePriceSuccess() throws Exception {
        String request = """
                {
                    "origin": "Istanbul",
                    "destination": "Ankara",
                    "weight": 5.0,
                    "width": 20,
                    "height": 30,
                    "depth": 40
                }
                """;

        mockMvc.perform(post("/api/cargo/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bestProvider").exists())
                .andExpect(jsonPath("$.bestPrice").exists())
                .andExpect(jsonPath("$.allPrices").isArray());
    }
}
