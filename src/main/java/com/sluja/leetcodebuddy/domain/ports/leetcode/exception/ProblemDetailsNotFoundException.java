package com.sluja.leetcodebuddy.domain.ports.leetcode.exception;

import java.util.Map;

import com.sluja.leetcodebuddy.domain.shared.exception.BaseApplicationException;

public abstract class ProblemDetailsNotFoundException extends BaseApplicationException {

    public ProblemDetailsNotFoundException(final String errorMessage) {
        super(errorMessage);
    }

    public ProblemDetailsNotFoundException(final String errorMessage, final Map<String,String> attributes) {
        super(errorMessage, attributes);
    }

}
