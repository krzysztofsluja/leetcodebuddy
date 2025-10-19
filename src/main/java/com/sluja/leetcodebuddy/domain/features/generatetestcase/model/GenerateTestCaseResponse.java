package com.sluja.leetcodebuddy.domain.features.generatetestcase.model;

import java.util.List;

import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;

public record GenerateTestCaseResponse(LeetCodeProblemSlug questionSlug,
                                       List<GeneratedTestCase> generatedTestCases) {

}
