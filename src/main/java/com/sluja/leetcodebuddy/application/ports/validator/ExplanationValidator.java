package com.sluja.leetcodebuddy.application.ports.validator;

public interface ExplanationValidator {
    
    void validate(final String explanation) throws ValidationException;
}

