package com.sluja.leetcodebuddy.infrastructure.configuration;

import java.util.function.Function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMTool;
import com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools.GetLeetCodeProblemDetailsAITool;
import com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools.GetLeetCodeProblemDetailsAITool.ProblemDetailsRequest;

import lombok.RequiredArgsConstructor;

@Configuration(proxyBeanMethods = false)
@RequiredArgsConstructor
public class AiToolConfiguration {

    final GetProblemDetailsPort<LeetCodeProblemDetails, LeetCodeProblemSlug> getProblemDetailsPort;

    @Bean
    public LLMTool<ProblemDetailsRequest, LeetCodeProblemDetails> getLeetCodeProblemDetailsAIToolBean() {
        return new GetLeetCodeProblemDetailsAITool(getProblemDetailsPort);
    }

    @Bean(name = "getLeetCodeProblemDetailsAITool")
    @Description("Get LeetCode problem details for a given problem slug")
    public Function<ProblemDetailsRequest, LeetCodeProblemDetails> getLeetCodeProblemDetailsAITool() {
        return getLeetCodeProblemDetailsAIToolBean();
    }

}
