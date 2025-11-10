package com.sluja.leetcodebuddy.domain.features.explainme.model;

import org.apache.commons.lang3.StringUtils;

import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMResponse;

public record ExplainMeResult(
    String explanation
) implements LLMResponse {

    public ExplainMeResult {
        if (StringUtils.isBlank(explanation)) {
            throw new IllegalArgumentException("Explanation cannot be null or blank");
        }
    }
}

