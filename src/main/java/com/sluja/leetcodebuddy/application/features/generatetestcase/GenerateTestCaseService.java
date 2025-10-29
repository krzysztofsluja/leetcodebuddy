package com.sluja.leetcodebuddy.application.features.generatetestcase;

import com.sluja.leetcodebuddy.application.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.exception.NotGeneratedTestCaseException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseRequest;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseResponse;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.usecase.GenerateTestCaseUseCase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class GenerateTestCaseService implements GenerateTestCaseUseCase {

    private final StructuredOutputLLMPort structuredOutputLLMPort;

    @Override
    public GenerateTestCaseResponse generateTestCase(final GenerateTestCaseRequest request) throws NotGeneratedTestCaseException {
        try {
            return structuredOutputLLMPort.generateResponse(request, GenerateTestCaseResponse.class);
        } catch (final LLMInteractionFailedException e) {
            log.error("Failed to generate test cases", e);
            throw new NotGeneratedTestCaseException();
        }
    }
}
