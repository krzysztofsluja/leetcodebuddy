package com.sluja.leetcodebuddy.application.features.generatetestcase;

import java.util.List;

import com.sluja.leetcodebuddy.application.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.exception.NotGeneratedTestCaseException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseRequest;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseResponse;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.TestCaseDifficulty;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.usecase.GenerateTestCaseUseCase;
import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools.GetLeetCodeProblemDetailsAITool;
import com.sluja.leetcodebuddy.infrastructure.factory.LLMProviderFactory;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class GenerateTestCaseService implements GenerateTestCaseUseCase {

    private final LLMProviderFactory llmProviderFactory;
    private final SystemPromptProvider promptProvider;
    private final GetLeetCodeProblemDetailsAITool getLeetCodeProblemDetailsAITool;


    @Override
    public GenerateTestCaseResponse generateTestCase(
            final String userMessage,
            final TestCaseDifficulty difficulty,
            final int testCaseAmount,
            final String providerName
    ) throws NotGeneratedTestCaseException {
        try {
            final StructuredOutputLLMPort llmPort = llmProviderFactory.getProvider(
                    providerName, 
                    StructuredOutputLLMPort.class
            );
            
            final var request = new GenerateTestCaseRequest(
                //TODO: validate if user message is plain question slug
                    new LeetCodeProblemSlug(userMessage),
                    promptProvider,
                    difficulty,
                    testCaseAmount,
                    List.of(getLeetCodeProblemDetailsAITool));
            
            return llmPort.generateResponse(request, GenerateTestCaseResponse.class);
        } catch (final LLMInteractionFailedException | IllegalArgumentException e) {
            log.error(String.format("Failed to generate test cases, reason: %s", e.getMessage()), e);
            throw new NotGeneratedTestCaseException();  
        }
    }
}
