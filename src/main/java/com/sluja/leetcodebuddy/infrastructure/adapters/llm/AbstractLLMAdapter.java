package com.sluja.leetcodebuddy.infrastructure.adapters.llm;

import org.apache.commons.lang3.StringUtils;

import com.sluja.leetcodebuddy.application.ports.llm.LLMInteractionPort;

public abstract sealed class AbstractLLMAdapter implements LLMInteractionPort permits OpenAIAdapter {

    private final String modelName;

    protected AbstractLLMAdapter(final String modelName) {
        if (StringUtils.isBlank(modelName)) {
            throw new IllegalArgumentException("Model name cannot be null or blank");
        }
        this.modelName = modelName;
    }

    @Override
    public final String getModelName() {
        return modelName;
    }
}