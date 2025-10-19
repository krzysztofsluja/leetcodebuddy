package com.sluja.leetcodebuddy.domain.features.generatetestcase.exception;

import com.sluja.leetcodebuddy.domain.shared.exception.BaseApplicationException;

public abstract class GenerateTestCaseGenericException extends BaseApplicationException {

    public GenerateTestCaseGenericException() {
        super("An unexpected error occurred while generating test cases");
    }

    public GenerateTestCaseGenericException(final String errorMessage) {
        super(errorMessage);
    }

}
