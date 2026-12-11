package com.tylercave.royalty_ledger.rightsholder;

import com.tylercave.royalty_ledger.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static com.tylercave.royalty_ledger.rightsholder.RightsHolderType.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
public class RightsHolderControllerTests {
    @Autowired private MockMvc mockMvc;
    @Autowired private RightsHolderRepository repository;

    @BeforeEach
    void StartFresh() {
        repository.deleteAll();
    }

    @Test
    void createReturns201WithLocationAndBody() throws Exception {
        String json = """
                {"name":"Jane Writer","type":"WRITER","email":"jane@example.com"}
                """;

        mockMvc.perform(post("/api/rights-holders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Jane Writer"))
                .andExpect(jsonPath("$.type").value("WRITER"));
    }

    @Test
    void getByIdReturns200() throws Exception {
        RightsHolder saved = repository.save(new RightsHolder("Tyler Tester", WRITER, "tyler@example.com"));

        mockMvc.perform(get("/api/rights-holders/{id}", saved.getId())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.name").value(saved.getName()));

    }

    @Test
    void getMissingIdReturns404() throws Exception {
        mockMvc.perform(get("/api/rights-holders/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Resource not found"))
                .andExpect(jsonPath("$.detail").value("Rights holder 999 not found."));
    }

    @Test
    void blankNameReturns400WithFieldError() throws Exception {
        String json = """
                {"name":"","type":"WRITER"}
                """;

        mockMvc.perform(post("/api/rights-holders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists());
    }

    @Test
    void blankNameAndBadEmailReturns400WithFieldErrors() throws Exception {
        String json = """
                {"name":"","type":"WRITER","email":"bad-email"}
                """;

        mockMvc.perform(post("/api/rights-holders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.email").exists());
    }

    @Test
    void validationFailureSavesNothing() throws Exception {
        String json = """
                {"name":"","type":"WRITER"}
                """;

        mockMvc.perform(post("/api/rights-holders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());

        assertThat(repository.count()).isZero();
    }
}
