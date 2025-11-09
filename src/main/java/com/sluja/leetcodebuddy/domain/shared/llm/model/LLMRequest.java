package com.sluja.leetcodebuddy.domain.shared.llm.model;

import java.util.List;
import java.util.Map;

import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;

import lombok.Getter;

@Getter
public abstract class LLMRequest {

    protected String systemMessage;
    protected String userMessage;
    protected List<String> toolNames;

    protected LLMRequest(
        final SystemPromptProvider promptProvider,
        final String promptKey,
        final Map<String, String> placeholders,
        final String userMessage,
        final List<String> toolNames
    ) {
        this.systemMessage = promptProvider.getSystemPrompt(promptKey, placeholders);
        this.userMessage = userMessage;
        this.toolNames = toolNames;
    }
}
