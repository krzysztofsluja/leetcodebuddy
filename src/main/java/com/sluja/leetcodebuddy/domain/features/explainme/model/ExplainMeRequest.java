package com.sluja.leetcodebuddy.domain.features.explainme.model;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;

import lombok.Getter;

@Getter
public class ExplainMeRequest extends LLMRequest {

    private static final String PROMPT_KEY = "explain-me";

    private final ExplanationLevel level;

    public ExplainMeRequest(final LeetCodeProblemSlug problemSlug,
                            final SystemPromptProvider promptProvider,
                            final ExplanationLevel level,
                            final List<String> toolNames) {
        if (Objects.isNull(level)) {
            throw new IllegalArgumentException("Explanation level cannot be null");
        }

        this.level = level;
        super(promptProvider,
            PROMPT_KEY,
            Map.of("level", level.getDescription()),
            prepareUserMessage(problemSlug),
            toolNames);
    }

    private static String prepareUserMessage(final LeetCodeProblemSlug problemSlug) {
        return String.format("Explain the problem: %s", problemSlug.questionSlug());
    }
}

