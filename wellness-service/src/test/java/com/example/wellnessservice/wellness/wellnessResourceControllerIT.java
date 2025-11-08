package com.example.wellnessservice.wellness;

import com.example.wellness.model.WellnessResource;
import com.example.wellness.repository.WellnessResourceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Testcontainers
public class WellnessResourceControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WellnessResourceRepository repository;

    @BeforeEach
    void setup() {
        repository.deleteAll();
        repository.save(new WellnessResource(
                null,
                "Mindfulness Basics",
                "mental-health",
                "Intro to mindfulness",
                "https://example.com"
        ));
    }

    @Test
    void testGetAllWellnessResources() throws Exception {
        mockMvc.perform(get("/api/wellness"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Mindfulness Basics"));
    }

    @Test
    void testCreateWellnessResource() throws Exception {
        String json = """
        {
          "title": "Yoga for Beginners",
          "category": "fitness",
          "description": "Gentle yoga intro",
          "url": "https://yoga.com"
        }
        """;

        mockMvc.perform(post("/api/wellness")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Yoga for Beginners"));
    }

    @Test
    void testDeleteWellnessResource() throws Exception {
        WellnessResource resource = repository.save(new WellnessResource(
                null,
                "Sleep Hygiene",
                "mental-health",
                "Better sleep habits",
                "https://sleep.com"
        ));

        mockMvc.perform(delete("/api/wellness/" + resource.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void testSearchByKeyword() throws Exception {
        mockMvc.perform(get("/api/wellness/search?keyword=Mindfulness"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Mindfulness Basics"));
    }

    @Test
    void testFilterByCategory() throws Exception {
        mockMvc.perform(get("/api/wellness/category/mental-health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].category").value("mental-health"));
    }
}