package com.sluja.leetcodebuddy.infrastructure.adapters.llm;

import org.apache.commons.lang3.StringUtils;

import com.sluja.leetcodebuddy.application.ports.llm.LLMInteractionPort;
import com.sluja.leetcodebuddy.domain.features.Feature;

public abstract class AbstractLLMAdapter implements LLMInteractionPort {

    private final String modelName;
    private final Feature feature;

    protected AbstractLLMAdapter(final String modelName,
                        final Feature feature) {
        if (StringUtils.isBlank(modelName)) {
            throw new IllegalArgumentException("Model name cannot be null or blank");
        }
        if (feature == null) {
            throw new IllegalArgumentException("Feature cannot be null");
        }
        this.modelName = modelName;
        this.feature = feature;
    }

    @Override
    public final String getModelName() {
        return modelName;
    }

    @Override
    public final Feature getFeature() {
        return feature;
    }
}