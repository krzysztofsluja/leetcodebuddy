package com.sluja.leetcodebuddy.domain.features.generatetestcase.model;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMTool;
import com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools.GetLeetCodeProblemDetailsAITool;

import lombok.Getter;

@Getter
public class GenerateTestCaseRequest extends LLMRequest {

    private static final String PROMPT_KEY = "generate-testcase";
    private static final int MIN_TEST_CASE_AMOUNT = 1;
    private static final int MAX_TEST_CASE_AMOUNT = 3;

    private final TestCaseDifficulty difficulty;
    private final int testCaseAmount;

    public GenerateTestCaseRequest(final LeetCodeProblemSlug problemSlug,
                                final SystemPromptProvider promptProvider,
                                final TestCaseDifficulty difficulty,
                                final int testCaseAmount,
                                final List<String> toolNames) {
            if (Objects.isNull(difficulty)) {
                throw new IllegalArgumentException("Difficulty cannot be null");
            }
            if (testCaseAmount < MIN_TEST_CASE_AMOUNT || testCaseAmount > MAX_TEST_CASE_AMOUNT) {
                throw new IllegalArgumentException("Test case amount must be between " + MIN_TEST_CASE_AMOUNT + " and " + MAX_TEST_CASE_AMOUNT);
            }
        
        this.difficulty = difficulty;
        this.testCaseAmount = testCaseAmount;
        super(promptProvider,
            PROMPT_KEY,
            Map.of("difficulty", difficulty.getDescription()),
            prepareUserMessage(problemSlug, testCaseAmount),
            toolNames);
    }

    private static String prepareUserMessage(final LeetCodeProblemSlug problemSlug, final int testCaseAmount) {
        return String.format("Generate %d test cases for the problem: %s", testCaseAmount, problemSlug.questionSlug());
    }
}
