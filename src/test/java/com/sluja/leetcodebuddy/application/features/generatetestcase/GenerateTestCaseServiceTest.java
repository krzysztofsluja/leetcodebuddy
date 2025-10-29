package com.sluja.leetcodebuddy.application.features.generatetestcase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.sluja.leetcodebuddy.domain.features.generatetestcase.exception.NotGeneratedTestCaseException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseRequest;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseResponse;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GeneratedTestCase;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.TestCaseDifficulty;
import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.application.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;

class GenerateTestCaseServiceTest {

    @Mock
    private StructuredOutputLLMPort llmPort;

    @Mock
    private GetProblemDetailsPort<LeetCodeProblemDetails, LeetCodeProblemSlug> getProblemDetailsPort;

    @InjectMocks
    private GenerateTestCaseService generateTestCaseService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGenerateTestCase() throws NotGeneratedTestCaseException, LLMInteractionFailedException {
        // Given
        final var request = new GenerateTestCaseRequest(
                "two-sum",
                TestCaseDifficulty.EASY,
                1,
                getProblemDetailsPort
        );
        final var expectedResponse = new GenerateTestCaseResponse(
                new LeetCodeProblemSlug("two-sum"),
                List.of(new GeneratedTestCase("input", "output", false))
        );

        when(llmPort.generateResponse(any(GenerateTestCaseRequest.class), eq(GenerateTestCaseResponse.class)))
                .thenReturn(expectedResponse);

        // When
        final var response = generateTestCaseService.generateTestCase(request);

        // Then
        assertEquals(expectedResponse, response);
    }
}