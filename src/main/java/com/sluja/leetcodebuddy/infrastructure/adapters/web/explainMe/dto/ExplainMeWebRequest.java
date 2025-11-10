package com.sluja.leetcodebuddy.infrastructure.adapters.web.explainMe.dto;

import com.sluja.leetcodebuddy.domain.features.explainme.model.ExplanationLevel;

public record ExplainMeWebRequest(
        String userMessage,
        ExplanationLevel level
) {
}
