package com.tylercave.royalty_ledger.track;

import com.tylercave.royalty_ledger.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
public class TrackControllerTests {
    @Autowired private MockMvc mockMvc;
    @Autowired private TrackRepository repository;

    @BeforeEach
    void startFresh() {
        repository.deleteAll();
    }

    @Test
    void createReturns201WithLocationAndBody() throws Exception {
        String json = """
                {"title":"Cool Song","artistName":"ME, BABY","genre":"Punk","isrc":"USRC12600001"}
                """;

        mockMvc.perform(post("/api/tracks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.title").value("Cool Song"))
                .andExpect(jsonPath("$.artistName").value("ME, BABY"))
                .andExpect(jsonPath("$.genre").value("Punk"))
                .andExpect(jsonPath("$.isrc").value("USRC12600001"));

    }

    @Test
    void getByIdReturns200() throws Exception {
        Track saved = repository.save(new Track("Song Title", "Best Artist", "Rock", "USRC12600004"));

        mockMvc.perform(get("/api/tracks/{id}", saved.getId())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.title").value(saved.getTitle()));
    }

    @Test
    void getMissingIdReturns404() throws Exception {
        mockMvc.perform(get("/api/tracks/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Resource not found"))
                .andExpect(jsonPath("$.detail").value("Track 999 not found."));
    }

    @Test
    void blankTitleReturns400WithFieldError() throws Exception {
        String json = """
                {"title":"","artistName":"Fake Artist"}
                """;

        mockMvc.perform(post("/api/tracks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.title").exists());
    }

    @Test
    void duplicateIsrcReturns409() throws Exception {
        String json = """
                {"title":"Cool Song 2","artistName":"ME, BABY","genre":"Punk","isrc":"USRC12600002"}
                """;

        repository.save(new Track("Cool Song 3", "Tyler Writer", "Punk","USRC12600002"));

        mockMvc.perform(post("/api/tracks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value("A track with ISRC USRC12600002 already exists."));

        assertThat(repository.count()).isEqualTo(1);
    }

    @Test
    void invalidIsrcReturns400() throws Exception {
        String json = """
                {"title":"Cool Song 2000","artistName":"ME, BABY","genre":"Punk","isrc":"bad"}
                """;

        mockMvc.perform(post("/api/tracks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.isrc").exists());
    }

    @Test
    void lowercaseIsrcReturns400() throws Exception {
        String json = """
                {"title":"Cool Song 2000","artistName":"ME, BABY","genre":"Punk","isrc":"usrc12600001"}
                """;

        mockMvc.perform(post("/api/tracks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.isrc").exists());
    }

}
