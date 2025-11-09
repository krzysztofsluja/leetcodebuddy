package com.sluja.leetcodebuddy.domain.features.generatetestcase.usecase;

import com.sluja.leetcodebuddy.domain.features.generatetestcase.exception.NotGeneratedTestCaseException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseResponse;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.TestCaseDifficulty;

public interface GenerateTestCaseUseCase {

    GenerateTestCaseResponse generateTestCase(
            final String userMessage,
            final TestCaseDifficulty difficulty,
            final int testCaseAmount,
            final String providerName
    ) throws NotGeneratedTestCaseException;
}
