package com.sluja.leetcodebuddy.application.ports.llm.exception;

import java.util.Map;

import com.sluja.leetcodebuddy.domain.shared.exception.BaseApplicationException;

public class LLMInteractionFailedException extends BaseApplicationException {

    public LLMInteractionFailedException(final String errorMessage) {
        super(errorMessage);
    }

    public LLMInteractionFailedException(final String errorMessage, final Map<String,String> attributes) {
        super(errorMessage, attributes);
    }

}
