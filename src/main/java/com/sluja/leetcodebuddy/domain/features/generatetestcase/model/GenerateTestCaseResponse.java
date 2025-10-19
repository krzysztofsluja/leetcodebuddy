package com.sluja.leetcodebuddy.domain.features.generatetestcase.model;

import java.util.List;

import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMResponse;

public record GenerateTestCaseResponse(LeetCodeProblemSlug questionSlug,
                                       List<GeneratedTestCase> generatedTestCases) implements LLMResponse {

}
