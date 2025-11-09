package com.sluja.leetcodebuddy.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools.GetLeetCodeProblemDetailsAITool;

@Configuration
public class AiToolConfiguration {

    @Bean
    public GetLeetCodeProblemDetailsAITool getLeetCodeProblemDetailsAITool(
            final GetProblemDetailsPort<LeetCodeProblemDetails, LeetCodeProblemSlug> getProblemDetailsPort) {
        return new GetLeetCodeProblemDetailsAITool(getProblemDetailsPort);
    }

}
