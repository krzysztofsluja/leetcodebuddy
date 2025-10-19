package com.sluja.leetcodebuddy.domain.shared.llm.exception;

import java.util.Map;

public class EmptyLLMResponseException extends LLMInteractionGenericException {

    public EmptyLLMResponseException(final String providerName) {
        super("The LLM provider returned an empty response", Map.of("providerName", providerName));
    }
}
