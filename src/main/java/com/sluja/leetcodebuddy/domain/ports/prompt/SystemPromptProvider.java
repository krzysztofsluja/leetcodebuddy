package com.sluja.leetcodebuddy.domain.ports.prompt;

import java.util.Map;

@FunctionalInterface
public interface SystemPromptProvider {

    String getSystemPrompt(String promptKey, Map<String, String> placeholders);
}

