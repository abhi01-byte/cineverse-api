package com.cineverse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration test that boots the full Spring context against the in-memory
 * H2 test database and verifies the main endpoints behave correctly.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private static final String SAMPLE =
            "{\"title\":\"Inception\",\"genre\":\"Sci-Fi\",\"language\":\"English\","
            + "\"releaseYear\":2010,\"rating\":8.8,\"duration\":148,\"director\":\"Christopher Nolan\"}";

    @Test
    void createAndFetchMovie() throws Exception {
        mockMvc.perform(post("/movies").contentType(MediaType.APPLICATION_JSON).content(SAMPLE))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Inception"));

        mockMvc.perform(get("/movies"))
                .andExpect(status().isOk());
    }

    @Test
    void validationFailsForBlankFields() throws Exception {
        String invalid = "{\"title\":\"\",\"genre\":\"\",\"language\":\"\","
                + "\"releaseYear\":1800,\"rating\":15,\"duration\":0,\"director\":\"\"}";

        mockMvc.perform(post("/movies").contentType(MediaType.APPLICATION_JSON).content(invalid))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors").isArray());
    }

    @Test
    void returns404WhenMovieNotFound() throws Exception {
        mockMvc.perform(get("/movies/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void returns400ForInvalidSortField() throws Exception {
        mockMvc.perform(get("/movies").param("sortBy", "notARealField"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateAndDeleteMovie() throws Exception {
        String createdJson = mockMvc.perform(
                        post("/movies").contentType(MediaType.APPLICATION_JSON).content(SAMPLE))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        JsonNode node = objectMapper.readTree(createdJson);
        long id = node.get("id").asLong();

        // update
        String updated = SAMPLE.replace("8.8", "9.5");
        mockMvc.perform(put("/movies/" + id).contentType(MediaType.APPLICATION_JSON).content(updated))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.rating").value(9.5));

        // delete
        mockMvc.perform(delete("/movies/" + id))
                .andExpect(status().isNoContent());

        // gone
        mockMvc.perform(get("/movies/" + id))
                .andExpect(status().isNotFound());
    }
}
