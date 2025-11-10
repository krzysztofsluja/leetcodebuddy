package com.sluja.leetcodebuddy.application.ports.llm;

import com.sluja.leetcodebuddy.domain.features.Feature;

public interface LLMInteractionPort {

    String getProviderName();
    
    String getModelName();

    Feature getFeature();
}
