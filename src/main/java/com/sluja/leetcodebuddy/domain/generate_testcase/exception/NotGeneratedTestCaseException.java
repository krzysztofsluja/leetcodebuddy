package com.sluja.leetcodebuddy.domain.generate_testcase.exception;

public class NotGeneratedTestCaseException extends GenerateTestCaseGenericException {
    
    public NotGeneratedTestCaseException() {
        super("No test cases can be generated");
    }
}
