package com.sluja.leetcodebuddy.application.features.explainme;

import java.util.List;

import com.sluja.leetcodebuddy.application.ports.llm.TextLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.application.ports.validator.ExplanationValidator;
import com.sluja.leetcodebuddy.application.ports.validator.ValidationException;
import com.sluja.leetcodebuddy.domain.features.Feature;
import com.sluja.leetcodebuddy.domain.features.Feature;
import com.sluja.leetcodebuddy.domain.features.explainme.exception.ExplanationNotGeneratedException;
import com.sluja.leetcodebuddy.domain.features.explainme.model.ExplanationLevel;
import com.sluja.leetcodebuddy.domain.features.explainme.model.ExplainMeRequest;
import com.sluja.leetcodebuddy.domain.features.explainme.model.ExplainMeResult;
import com.sluja.leetcodebuddy.domain.features.explainme.usecase.ExplainMeUseCase;
import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.infrastructure.factory.LLMProviderFactory;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class ExplainMeService implements ExplainMeUseCase {

    private final LLMProviderFactory llmProviderFactory;
    private final SystemPromptProvider promptProvider;
    private final ExplanationValidator explanationValidator;

    @Override
    public ExplainMeResult explainProblem(
            final String userMessage,
            final ExplanationLevel level,
            final String providerName) throws ExplanationNotGeneratedException {
        try {
            final TextLLMPort llmPort = llmProviderFactory.getProvider(providerName, Feature.EXPLAIN_ME, TextLLMPort.class);

            final var request = new ExplainMeRequest(
                    new LeetCodeProblemSlug(userMessage),
                    promptProvider,
                    level,
                    List.of("getLeetCodeProblemDetailsAITool"));

            final String explanation = llmPort.generateResponse(request);

            explanationValidator.validate(explanation);

            return new ExplainMeResult(explanation);
        } catch (final LLMInteractionFailedException | IllegalArgumentException | ValidationException e) {
            log.error(String.format("Failed to generate explanation, reason: %s", e.getMessage()), e);
            throw new ExplanationNotGeneratedException();
        }
    }
}

