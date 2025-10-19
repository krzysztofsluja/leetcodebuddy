package com.sluja.leetcodebuddy.domain.shared.llm.exception;

import java.util.Map;

import com.sluja.leetcodebuddy.domain.shared.exception.BaseApplicationException;

public abstract class LLMInteractionGenericException extends BaseApplicationException {


    public LLMInteractionGenericException() {
        super("An unexpected error occurred while interacting with the LLM provider", Map.of());
    }

    public LLMInteractionGenericException(final String errorMessage, final Map<String,String> attributes) {
        super(errorMessage, attributes);
    }
}
