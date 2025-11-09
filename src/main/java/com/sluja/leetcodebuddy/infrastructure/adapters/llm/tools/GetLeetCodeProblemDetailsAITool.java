package com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.ports.leetcode.exception.ProblemDetailsNotFoundException;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMTool;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetLeetCodeProblemDetailsAITool implements LLMTool{

    private final GetProblemDetailsPort<LeetCodeProblemDetails, LeetCodeProblemSlug> getProblemDetailsPort;

    @Tool(name = "getProblemDetails", description = "Get LeetCode problem details for a given problem slug")
    public LeetCodeProblemDetails getProblemDetails(@ToolParam(description = "The slug of the problem to get details for") final String questionSlug) {
        final LeetCodeProblemSlug slug = new LeetCodeProblemSlug(questionSlug);
        try {
            return getProblemDetailsPort.getProblemDetails(slug);
        } catch (final ProblemDetailsNotFoundException e) {
            return LeetCodeProblemDetails.empty(slug);
        }
    }
}
