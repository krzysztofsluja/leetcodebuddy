package com.sluja.leetcodebuddy.infrastructure.configuration;

import com.sluja.leetcodebuddy.application.features.generatetestcase.GenerateTestCaseService;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.usecase.GenerateTestCaseUseCase;
import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.infrastructure.factory.LLMProviderFactory;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools.GetLeetCodeProblemDetailsAITool;

@Configuration
public class FeaturesConfiguration {

    @Bean
    public GenerateTestCaseUseCase generateTestCaseUseCase(
            final LLMProviderFactory llmProviderFactory,
            final SystemPromptProvider systemPromptProvider,
            final GetLeetCodeProblemDetailsAITool getLeetCodeProblemDetailsAITool
    ) {
        return new GenerateTestCaseService(
                llmProviderFactory,
                systemPromptProvider,
                getLeetCodeProblemDetailsAITool
        );
    }
}
