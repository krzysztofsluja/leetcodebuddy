package com.sluja.leetcodebuddy.domain.features.generatetestcase.exception;

public class NotGeneratedTestCaseException extends GenerateTestCaseGenericException {
    
    public NotGeneratedTestCaseException() {
        super("No test cases can be generated");
    }
}
