package com.sluja.leetcodebuddy.domain.features.explainme.exception;

public class ExplainMeGenericException extends RuntimeException {
    
    public ExplainMeGenericException(final String message) {
        super(message);
    }
    
    public ExplainMeGenericException(final String message, final Throwable cause) {
        super(message, cause);
    }
}

