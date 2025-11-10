package com.sluja.leetcodebuddy.infrastructure.adapters.web.explainMe.controller;

import com.sluja.leetcodebuddy.domain.features.explainme.exception.ExplanationNotGeneratedException;
import com.sluja.leetcodebuddy.domain.features.explainme.model.ExplainMeResult;
import com.sluja.leetcodebuddy.domain.features.explainme.usecase.ExplainMeUseCase;
import com.sluja.leetcodebuddy.infrastructure.adapters.web.explainMe.dto.ExplainMeWebRequest;
import com.sluja.leetcodebuddy.infrastructure.adapters.web.explainMe.dto.ExplainMeWebResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/explanation")
@RequiredArgsConstructor
public class ExplainMeController {

    private final ExplainMeUseCase explainMeUseCase;

    @PostMapping("/explain")
    public ResponseEntity<ExplainMeWebResponse> explainProblem(
            @RequestBody ExplainMeWebRequest request,
            @RequestHeader(value = "X-LLM-Provider", required = false) String providerName
    ) throws ExplanationNotGeneratedException {
        ExplainMeResult result = explainMeUseCase.explainProblem(
                request.userMessage(),
                request.level(),
                providerName
        );
        return ResponseEntity.ok(new ExplainMeWebResponse(result.explanation()));
    }

    @ExceptionHandler(ExplanationNotGeneratedException.class)
    public ResponseEntity<String> handleExplanationNotGeneratedException(final ExplanationNotGeneratedException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
    }
}
