package com.sluja.leetcodebuddy.infrastructure.adapters.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseResponse;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GeneratedTestCase;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.TestCaseDifficulty;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.usecase.GenerateTestCaseUseCase;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.infrastructure.adapters.web.generateTestcase.controller.GenerateTestCaseController;
import com.sluja.leetcodebuddy.infrastructure.adapters.web.generateTestcase.dto.GenerateTestCaseWebRequest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(GenerateTestCaseController.class)
class TestCaseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private GenerateTestCaseUseCase generateTestCaseUseCase;

    @Test
    void should_generateTestCase() throws Exception {
        GenerateTestCaseWebRequest request = new GenerateTestCaseWebRequest("two-sum", TestCaseDifficulty.EASY, 1);
        GenerateTestCaseResponse response = new GenerateTestCaseResponse(
                new LeetCodeProblemSlug("two-sum"),
                Collections.singletonList(new GeneratedTestCase("input", "output", false))
        );

        when(generateTestCaseUseCase.generateTestCase(anyString(), any(TestCaseDifficulty.class), anyInt(), anyString()))
                .thenReturn(response);

        mockMvc.perform(post("/api/v1/test-cases/generate")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
                .header("X-LLM-Provider", "openai"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.questionSlug").value("two-sum"));
    }
    
    @Test
    void should_generateTestCaseWithoutProviderHeader() throws Exception {
        GenerateTestCaseWebRequest request = new GenerateTestCaseWebRequest("two-sum", TestCaseDifficulty.EASY, 1);
        GenerateTestCaseResponse response = new GenerateTestCaseResponse(
                new LeetCodeProblemSlug("two-sum"),
                Collections.singletonList(new GeneratedTestCase("input", "output", false))
        );

        when(generateTestCaseUseCase.generateTestCase(anyString(), any(TestCaseDifficulty.class), anyInt(), anyString()))
                .thenReturn(response);

        mockMvc.perform(post("/api/v1/test-cases/generate")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.questionSlug").value("two-sum"));
    }
}
