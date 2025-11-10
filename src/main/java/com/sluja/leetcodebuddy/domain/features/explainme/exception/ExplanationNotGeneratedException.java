package com.sluja.leetcodebuddy.domain.features.explainme.exception;

public class ExplanationNotGeneratedException extends ExplainMeGenericException {
    
    public ExplanationNotGeneratedException() {
        super("Failed to generate explanation for the problem");
    }
}

