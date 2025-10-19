package com.sluja.leetcodebuddy.domain.generate_testcase.model;

import java.util.List;

import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;

public record GenerateTestCaseResponse(LeetCodeProblemSlug questionSlug,
                                       List<GeneratedTestCase> generatedTestCases) {

}
