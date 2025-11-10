package com.sluja.leetcodebuddy.infrastructure.adapters.web.generateTestcase.controller;

import com.sluja.leetcodebuddy.domain.features.generatetestcase.exception.NotGeneratedTestCaseException;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.model.GenerateTestCaseResponse;
import com.sluja.leetcodebuddy.domain.features.generatetestcase.usecase.GenerateTestCaseUseCase;
import com.sluja.leetcodebuddy.infrastructure.adapters.web.generateTestcase.dto.GenerateTestCaseWebRequest;
import com.sluja.leetcodebuddy.infrastructure.adapters.web.generateTestcase.dto.GenerateTestCaseWebResponse;
import com.sluja.leetcodebuddy.infrastructure.adapters.web.generateTestcase.dto.GeneratedTestCaseWeb;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/v1/test-cases")
@RequiredArgsConstructor
public class GenerateTestCaseController {

    private final GenerateTestCaseUseCase generateTestCaseUseCase;

    @PostMapping("/generate")
    public ResponseEntity<GenerateTestCaseWebResponse> generateTestCase(
            @RequestBody GenerateTestCaseWebRequest request,
            @RequestHeader(value = "X-LLM-Provider", required = false) String providerName
    ) throws NotGeneratedTestCaseException {
        //TODO: validation 
        GenerateTestCaseResponse response = generateTestCaseUseCase.generateTestCase(
                request.userMessage(),
                request.difficulty(),
                request.testCaseAmount(),
                providerName
        );
        return ResponseEntity.ok(toWebResponse(response));
    }

    @ExceptionHandler(NotGeneratedTestCaseException.class)
    public ResponseEntity<String> handleNotGeneratedTestCaseException(final NotGeneratedTestCaseException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getErrorMessage());
    }

    private GenerateTestCaseWebResponse toWebResponse(GenerateTestCaseResponse response) {
        return new GenerateTestCaseWebResponse(
                response.questionSlug().questionSlug(),
                response.generatedTestCases().stream()
                        .map(testCase -> new GeneratedTestCaseWeb(
                                testCase.content(),
                                testCase.expectedResult(),
                                testCase.edgeTestCase()))
                        .collect(Collectors.toList())
        );
    }
}
