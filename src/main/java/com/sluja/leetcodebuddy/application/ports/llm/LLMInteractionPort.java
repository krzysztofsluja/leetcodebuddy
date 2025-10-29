package com.sluja.leetcodebuddy.application.ports.llm;

public interface LLMInteractionPort {

    String getProviderName();
    
    String getModelName();
}
