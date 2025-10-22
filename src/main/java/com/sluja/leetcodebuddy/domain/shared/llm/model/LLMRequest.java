package com.sluja.leetcodebuddy.domain.shared.llm.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public abstract class LLMRequest {

    protected String systemMessage;
    protected String userMessage;
    protected String model;
}
