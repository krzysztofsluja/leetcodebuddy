package com.sluja.leetcodebuddy.infrastructure.adapters.web.generateTestcase.dto;

import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.TestCaseDifficulty;

public record GenerateTestCaseWebRequest(
        String userMessage,
        TestCaseDifficulty difficulty,
        int testCaseAmount
) {
}
