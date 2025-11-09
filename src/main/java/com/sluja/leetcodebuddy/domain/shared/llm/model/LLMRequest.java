package com.sluja.leetcodebuddy.domain.shared.llm.model;

import java.util.List;
import java.util.Map;

import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;

import lombok.Getter;

@Getter
public abstract class LLMRequest {

    protected String systemMessage;
    protected String userMessage;
    protected List<LLMTool> tools;
    protected List<String> toolNames;

    protected LLMRequest(
        final SystemPromptProvider promptProvider,
        final String promptKey,
        final Map<String, String> placeholders,
        final String userMessage,
        final List<LLMTool> tools
    ) {
        this.systemMessage = promptProvider.getSystemPrompt(promptKey, placeholders);
        this.userMessage = userMessage;
        this.tools = tools;
        this.toolNames = tools.stream()
            .map(llmTool -> llmTool.getClass().getSimpleName())
            .map(s -> Character.toLowerCase(s.charAt(0)) + s.substring(1)) 
            .toList();
    }
}
