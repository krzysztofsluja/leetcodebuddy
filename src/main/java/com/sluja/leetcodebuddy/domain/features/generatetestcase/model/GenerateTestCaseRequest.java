package com.sluja.leetcodebuddy.domain.features.generatetestcase.model;

import java.util.Objects;

import org.apache.commons.lang3.StringUtils;

import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;

public record  GenerateTestCaseRequest(String userMessage,
                                       TestCaseDifficulty difficulty,
                                       int testCaseAmount,
                                       LeetCodeProblemDetails problemDetails) implements LLMRequest {

    public GenerateTestCaseRequest {
        if(StringUtils.isBlank(userMessage)) {
            throw new IllegalArgumentException("User message cannot be blank");
        }
        if(Objects.isNull(difficulty)) {
            throw new IllegalArgumentException("Difficulty cannot be null");
        }
        if(testCaseAmount < 1 || testCaseAmount > 3) {
            throw new IllegalArgumentException("Test case amount must be between 1 and 3");
        }
    }

}
