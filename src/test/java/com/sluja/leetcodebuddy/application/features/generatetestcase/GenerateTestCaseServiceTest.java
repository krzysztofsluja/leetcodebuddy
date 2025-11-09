package com.sluja.leetcodebuddy.application.features.generatetestcase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.sluja.leetcodebuddy.application.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.exception.NotGeneratedTestCaseException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseRequest;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseResponse;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GeneratedTestCase;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.TestCaseDifficulty;
import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools.GetLeetCodeProblemDetailsAITool;
import com.sluja.leetcodebuddy.infrastructure.factory.LLMProviderFactory;

class GenerateTestCaseServiceTest {

    @Mock
    private LLMProviderFactory llmProviderFactory;

    @Mock
    private StructuredOutputLLMPort llmPort;

    @Mock
    private SystemPromptProvider promptProvider;

    @Mock
    private GetLeetCodeProblemDetailsAITool getLeetCodeProblemDetailsAITool;

    private GenerateTestCaseService generateTestCaseService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        generateTestCaseService = new GenerateTestCaseService(
                llmProviderFactory,
                promptProvider,
                getLeetCodeProblemDetailsAITool);
    }

    @Test
    void shouldGenerateTestCase() throws NotGeneratedTestCaseException, LLMInteractionFailedException {
        // Given
        final String userMessage = "two-sum";
        final TestCaseDifficulty difficulty = TestCaseDifficulty.EASY;
        final int testCaseAmount = 1;
        final String providerName = "openai";

        final var expectedResponse = new GenerateTestCaseResponse(
                new LeetCodeProblemSlug("two-sum"),
                List.of(new GeneratedTestCase("input", "output", false))
        );

        when(llmProviderFactory.getProvider(eq(providerName), eq(StructuredOutputLLMPort.class))).thenReturn(llmPort);
        when(promptProvider.getSystemPrompt(anyString(), anyMap())).thenReturn("prompt");
        when(llmPort.generateResponse(any(GenerateTestCaseRequest.class), eq(GenerateTestCaseResponse.class)))
                .thenReturn(expectedResponse);

        // When
        final var response = generateTestCaseService.generateTestCase(userMessage, difficulty, testCaseAmount, providerName);

        // Then
        assertEquals(expectedResponse, response);
    }
}