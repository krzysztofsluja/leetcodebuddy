package com.sluja.leetcodebuddy.infrastructure.configuration;

import com.sluja.leetcodebuddy.application.features.explainme.ExplainMeService;
import com.sluja.leetcodebuddy.application.features.generatetestcase.GenerateTestCaseService;
import com.sluja.leetcodebuddy.application.ports.validator.ExplanationValidator;
import com.sluja.leetcodebuddy.domain.features.explainme.usecase.ExplainMeUseCase;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.usecase.GenerateTestCaseUseCase;
import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;
import com.sluja.leetcodebuddy.infrastructure.factory.LLMProviderFactory;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeaturesConfiguration {

    @Bean
    public GenerateTestCaseUseCase generateTestCaseUseCase(
            final LLMProviderFactory llmProviderFactory,
            final SystemPromptProvider systemPromptProvider
    ) {
        return new GenerateTestCaseService(
                llmProviderFactory,
                systemPromptProvider);
    }

    @Bean
    public ExplainMeUseCase explainMeUseCase(
            final LLMProviderFactory llmProviderFactory,
            final SystemPromptProvider systemPromptProvider,
            final ExplanationValidator explanationValidator
    ) {
        return new ExplainMeService(
                llmProviderFactory,
                systemPromptProvider,
                explanationValidator);
    }
}
