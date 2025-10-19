package com.sluja.leetcodebuddy.domain.shared.llm.exception;

import java.util.Map;

public class StructuredOutputNotGeneratedException extends LLMInteractionGenericException {

    public StructuredOutputNotGeneratedException(final String providerName, final String responseFormatClassName) {
        super("The LLM provider returned a response that did not match the expected structured output", Map.of("providerName", providerName, "responseFormatClassName", responseFormatClassName));
    }
}
