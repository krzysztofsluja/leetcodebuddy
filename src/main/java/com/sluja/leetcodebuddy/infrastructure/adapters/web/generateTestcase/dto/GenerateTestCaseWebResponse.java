package com.sluja.leetcodebuddy.infrastructure.adapters.web.generateTestcase.dto;

import java.util.List;

public record GenerateTestCaseWebResponse(
        String questionSlug,
        List<GeneratedTestCaseWeb> generatedTestCases
) {
}
