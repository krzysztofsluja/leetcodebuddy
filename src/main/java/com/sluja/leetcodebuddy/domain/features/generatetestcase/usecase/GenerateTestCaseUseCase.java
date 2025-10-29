package com.sluja.leetcodebuddy.domain.features.generatetestcase.usecase;

import com.sluja.leetcodebuddy.domain.features.generatetestcase.exception.NotGeneratedTestCaseException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseRequest;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseResponse;

public interface GenerateTestCaseUseCase {

    GenerateTestCaseResponse generateTestCase(final GenerateTestCaseRequest request) throws NotGeneratedTestCaseException;
}
