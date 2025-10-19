package com.sluja.leetcodebuddy.domain.features.explainproblem.model;

import java.util.Objects;

import org.apache.commons.lang3.StringUtils;

import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;

public record ExplainProblemRequest(String userMessage,
                                    LeetCodeProblemDetails problemDetails) {

    public ExplainProblemRequest {
        if(StringUtils.isBlank(userMessage)) {
            throw new IllegalArgumentException("User message cannot be blank");
        }
        if(Objects.isNull(problemDetails)) {
            throw new IllegalArgumentException("Problem details cannot be null");
        }
    }

}
