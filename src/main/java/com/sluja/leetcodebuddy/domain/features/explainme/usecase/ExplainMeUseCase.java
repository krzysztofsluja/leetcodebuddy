package com.sluja.leetcodebuddy.domain.features.explainme.usecase;

import com.sluja.leetcodebuddy.domain.features.explainme.exception.ExplanationNotGeneratedException;
import com.sluja.leetcodebuddy.domain.features.explainme.model.ExplanationLevel;
import com.sluja.leetcodebuddy.domain.features.explainme.model.ExplainMeResult;

public interface ExplainMeUseCase {

    ExplainMeResult explainProblem(
            final String userMessage,
            final ExplanationLevel level,
            final String providerName
    ) throws ExplanationNotGeneratedException;
}

