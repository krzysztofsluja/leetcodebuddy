package com.sluja.leetcodebuddy.domain.features.generatetestcase.model;

import org.apache.commons.lang3.StringUtils;

public record GeneratedTestCase(String content,
                                String expectedResult,
                                boolean edgeTestCase) {

    public GeneratedTestCase {
        if (StringUtils.isBlank(content)) {
            throw new IllegalArgumentException("Content cannot be blank");
        }
        if (StringUtils.isBlank(expectedResult)) {
            throw new IllegalArgumentException("Expected result cannot be blank");
        }
    }

}
